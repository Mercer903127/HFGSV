package hfgsv.db.entity.amz;

import hfgsv.db.entity.base.EntityBase;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AMZAuthority extends EntityBase {
    /**
     * 事件ID（12位）
     */
    private String eventId;

    /**
     * 权限ID（01-06）
     */
    private String athId;
}