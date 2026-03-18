package com.schoolclub.dto;

import com.schoolclub.entity.Activity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ActivityDTO extends Activity {
    private String clubName;
}
