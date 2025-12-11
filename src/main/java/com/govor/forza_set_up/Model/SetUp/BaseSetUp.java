package com.govor.forza_set_up.Model.SetUp;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "BaseSetUp")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BaseSetUp {

    private float aero;

    private float caster;

}
