package entity;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Permission {
    private Integer pid;
    private String pname;
    private String url;
}
