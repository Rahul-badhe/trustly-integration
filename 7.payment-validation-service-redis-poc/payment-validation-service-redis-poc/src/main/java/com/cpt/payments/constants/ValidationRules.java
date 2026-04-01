package com.cpt.payments.constants;

import com.cpt.payments.service.impl.validators.RequestStructureValidator;
import com.cpt.payments.service.impl.validators.DuplicateTxnValidator;

public enum ValidationRules {

	REQUEST_STRUCTURE_VALIDATION("REQUEST_STRUCTURE_VALIDATION", RequestStructureValidator.class),
	VALIDATION_CHECK2("VALIDATION_CHECK2", DuplicateTxnValidator.class);

    private final String name;
    private final Class<?> clazz;

    ValidationRules(String name, Class<?> clazz) {
        this.name = name;
        this.clazz = clazz;
    }

    public String getName() {
        return name;
    }

    public Class<?> getClazz() {
        return clazz;
    }

    public static ValidationRules fromName(String name) {
        for (ValidationRules type : ValidationRules.values()) {
            if (type.getName().equalsIgnoreCase(name)) {
                return type;
            }
        }
        
        return null;
    }
	
}
