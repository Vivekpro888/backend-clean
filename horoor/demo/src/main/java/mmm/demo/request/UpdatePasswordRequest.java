package mmm.demo.request;

import lombok.Data;
import mmm.demo.domain.VerificationType;

@Data
public class UpdatePasswordRequest {
    private String sendTo;
    private VerificationType verificationType;
}
