package TravelAgent.TravelAggregator.controller;

import TravelAgent.TravelAggregator.entity.History;
import TravelAgent.TravelAggregator.entity.User;
import TravelAgent.TravelAggregator.service.HistoryService;
import TravelAgent.TravelAggregator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/history")
public class HistoryController {

    @Autowired
    private HistoryService historyService;

    @Autowired
    private UserService userService;

    @GetMapping("/user/{userId}")
    public List<History> getUserHistory(@PathVariable Long userId) {
        Optional<User> userOpt = userService.getUserById(userId);
        if (userOpt.isPresent()) {
            return historyService.getHistoryByUser(userOpt.get());
        }
        throw new RuntimeException("User not found");
    }
}
