//package user_management.controllers;
// ONLY FOR TESTING DON'T PUSH TO PROD
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import user_management.api.UserLookup;
//import user_management.api.UserSummary;
//
//@RestController
//@RequestMapping("/internal/users")
//@RequiredArgsConstructor
//class InternalUserController {
//
//    private final UserLookup userLookup;
//
//    @GetMapping("/by-email/{email}")
//    ResponseEntity<UserSummary> byEmail(@PathVariable String email) {
//        return userLookup.findByEmail(email)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @GetMapping("/{id}")
//    ResponseEntity<UserSummary> byId(@PathVariable Long id) {
//        return userLookup.findById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//}
