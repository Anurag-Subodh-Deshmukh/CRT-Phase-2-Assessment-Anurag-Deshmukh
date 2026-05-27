// Q2 — Corrected Line Only
// -------------------------------------------------------
// Problem: ResponseEntity is constructed WITHOUT passing the User
// object, so the response body is always empty.
//
// Original (wrong) line:
//   return new ResponseEntity<>(HttpStatus.OK);
//
// Corrected line:
//   return new ResponseEntity<>(u, HttpStatus.OK);
//
// Full corrected method for reference:

@GetMapping("/{id}")
public ResponseEntity<User> getUser(@PathVariable Long id) {
    User u = service.findById(id);
    return new ResponseEntity<>(u, HttpStatus.OK);  // <-- fix: pass 'u' as body
}
