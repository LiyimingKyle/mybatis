package entity;

import lombok.*;

import java.util.Date;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {
    private Integer uid;
    private String uname;
    private String pwd;
    private Date lasttime;
    private List<Role> roles;
}
