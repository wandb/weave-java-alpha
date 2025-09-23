package com.weave.api.example;

import com.weave.api.client.WeaveTraceClient;
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient;
import com.weave.api.models.calls.CallStartParams;
import com.weave.api.models.calls.CallStartResponse;
import com.weave.api.models.calls.CallEndParams;
import com.weave.api.models.calls.CallEndResponse;
import com.weave.api.models.calls.CallReadParams;
import com.weave.api.models.calls.CallReadResponse;
import com.weave.api.models.calls.CallStreamQueryParams;
import com.weave.api.models.calls.CallStreamQueryResponse;
import com.weave.api.models.calls.CallStreamQueryParams.SortBy;
import com.weave.api.core.JsonValue;
import com.weave.api.core.http.StreamResponse;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main example demonstrating basic Weave Trace SDK usage.
 * 
 * This example shows how to:
 * 1. Initialize the SDK client
 * 2. Start a call
 * 3. End a call
 * 4. Read calls back from the server (single and multiple)
 * 
 * To run: ./gradlew :weave-trace-java-example:run
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Weave Trace SDK Test Application ===\n");

        WeaveTraceClient client;
        try {
            client = WeaveTraceOkHttpClient.fromEnv();
            System.out.println("✓ Client initialized successfully");
        } catch (Exception e) {
            System.err.println("Failed to initialize client. Make sure to set:");
            System.err.println("  - WANDB_USERNAME");
            System.err.println("  - WANDB_API_KEY");
            System.err.println("  - WEAVE_TRACE_BASE_URL (optional, defaults to https://trace.wandb.ai)");
            System.err.println("\nError: " + e.getMessage());
            return;
        }

        try {
            String projectId = "megatruong/testing";

            // ==========================================
            // ===            CREATE CALL             ===
            // ==========================================
            // Create a call start record
            CallStartParams.Start startCall = CallStartParams.Start.builder()
                .projectId(projectId)
                .opName("example.main_operation")
                .displayName("Wow this call came from Java!")
                .startedAt(OffsetDateTime.now())
                .inputs(
                    CallStartParams.Start.Inputs.builder()
                    .additionalProperties(
                        Map.of(
                            "question", JsonValue.from("What is the meaning of life?"),
                            "model", JsonValue.from("test-model")))
                    .build())
                .attributes(
                    CallStartParams.Start.Attributes.builder()
                    .build())
                .build();

            // Start the call (and get a response)
            CallStartResponse startResponse = client.calls().start(
                CallStartParams.builder()
                .start(startCall)
                .build());

            String callId = startResponse.id();
            System.out.println("✓ Started call with ID: " + callId);

            // ==========================================
            // ===            SIMULATE WORK           ===
            // ==========================================
            // Simulate some work
            System.out.println("\nPerforming some work...");
            Thread.sleep(1000); // Simulate processing time

            // ==========================================
            // ===              END CALL              ===
            // ==========================================
            // Create an end call record
            CallEndParams.End endCall = CallEndParams.End.builder()
                .projectId(projectId)
                .id(callId)
                .endedAt(OffsetDateTime.now())
                .output(JsonValue.from(Map.of(
                    "answer", "To create a call from Java",
                    "confidence", 0.01,
                    "processing_time_ms", 1000,
                    "nested", Map.of(
                        "source", "example",
                        "verified", true
                    )
                    )))
                .summary(CallEndParams.End.Summary.builder().build())
                .build();

            // End the call
            CallEndResponse endResponse = client.calls().end(
                CallEndParams.builder()
                .end(endCall)
                .build());

            System.out.println("✓ Ended call successfully");

            // ==========================================
            // ===              READ CALL             ===
            // ==========================================
            System.out.println("\n--- Reading Single Call ---");

            // Read the call back with all optional parameters
            CallReadParams readParams = CallReadParams.builder()
                .projectId(projectId)
                .id(callId)
                .includeCosts(true)
                .includeStorageSize(true)
                .includeTotalStorageSize(true)
                .build();

            CallReadResponse readResponse = client.calls().read(readParams);
            System.out.println("✓ Read call successfully");

            // The call() method returns an Optional<Call>
            readResponse.call().ifPresent(call -> {
                System.out.println("  Call ID: " + call.id());
                System.out.println("  Op Name: " + call.opName());
                System.out.println("  Started: " + call.startedAt());
                call.endedAt().ifPresent(endTime -> {
                    System.out.println("  Ended: " + endTime);
                    System.out.println("  Status: Completed");
                });
                if (!call.endedAt().isPresent()) {
                    System.out.println("  Status: In Progress");
                }

                // Display inputs and outputs
                System.out.println("  Inputs: " + call.inputs()._additionalProperties());
                System.out.println("  Output: " + call._output());
            });

            System.out.println("\n=== Test completed successfully! ===");

        } catch (Exception e) {
            System.err.println("\nError during execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Clean up resources
            client.close();
            System.out.println("\n✓ Client closed");
        }
    }
}