package com.stream.app.spring_stream_backend.playload;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder


public class CustomMessage {
   private String message;
   private boolean success = false; 
}
