package hfgsv.app.proto.form;

import hfgsv.framework.base.FormBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=true)
public class Proto01Form extends FormBase {
    private String username;
    private String email;
    private String msg;
    private String timestamp;
}
