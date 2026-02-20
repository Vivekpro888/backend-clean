package mmm.demo.model;

import lombok.Data;
import mmm.demo.domain.VerificationType;

@Data
public class TwoFactorAuth {

    private boolean isEnabled = false;
    private VerificationType sendTo;
}
