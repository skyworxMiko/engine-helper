package com.ilkeiapps.slik.indexhelper.bean.ext;

import com.ilkeiapps.slik.indexhelper.bean.SlikResultResponseAll;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SlikResultSuccessResponseAll extends SlikResultResponseAll {

    private String requestStatus;
}
