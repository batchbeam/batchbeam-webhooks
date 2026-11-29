package com.broadcastmail.webhooks.stripe;

import com.stripe.model.Event;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.broadcastmail.webhooks.config.StripeProperties;

import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/webhooks/stripe")
@RequiredArgsConstructor
public class StripeWebhookController {
    private final StripeSignatureVerifier webhookSignatureVerifier;
    private final StripeProperties stripeProperties;
    private final StripeWebhookService stripeWebhookService;


    @PostMapping
    public ResponseEntity<Void> receive(
            @RequestBody String payload,
            @RequestHeader Map<String, String> rawHeaders
    ) {
        Event event = webhookSignatureVerifier.verify(stripeProperties.webhookSecret(), payload, lowercaseKeys(rawHeaders));
        stripeWebhookService.process(event);
        return ResponseEntity.ok().build();
    }

    private static Map<String, String> lowercaseKeys(Map<String, String> headers) {
        return headers.entrySet().stream()
                .collect(Collectors.toMap(e -> e.getKey().toLowerCase(Locale.ROOT), Map.Entry::getValue, (a, b) -> a));
    }
}
