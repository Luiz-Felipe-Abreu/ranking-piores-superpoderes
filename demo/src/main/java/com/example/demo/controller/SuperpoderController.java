import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/superpoderes")
public class SuperpoderController {

    @Autowired
    private SuperpoderRepository superpoderRepository;

    @GetMapping
    public List<Superpoder> getAllSuperpoderes() {
        return superpoderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Superpoder> getSuperpoderById(@PathVariable Long id) {
        return superpoderRepository.findById(id)
                .map(superpoder -> ResponseEntity.ok().body(superpoder))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Superpoder createSuperpoder(@RequestBody Superpoder superpoder) {
        return superpoderRepository.save(superpoder);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Superpoder> updateSuperpoder(@PathVariable Long id, @RequestBody Superpoder superpoderDetails) {
        return superpoderRepository.findById(id)
                .map(superpoder -> {
                    superpoder.setNome(superpoderDetails.getNome());
                    superpoder.setDescricao(superpoderDetails.getDescricao());
                    superpoder.setNivelInutilidade(superpoderDetails.getNivelInutilidade());
                    Superpoder updatedSuperpoder = superpoderRepository.save(superpoder);
                    return ResponseEntity.ok().body(updatedSuperpoder);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSuperpoder(@PathVariable Long id) {
        return superpoderRepository.findById(id)
                .map(superpoder -> {
                    superpoderRepository.delete(superpoder);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}