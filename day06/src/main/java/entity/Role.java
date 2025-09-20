package entity;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Role {
    private Integer rid;
    private String rname;
    private List<Permission> permissions;
}
