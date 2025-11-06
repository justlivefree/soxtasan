package org.ozbema.soxtasan.core.parsers;

import org.ozbema.soxtasan.core.enums.FieldType;
import org.ozbema.soxtasan.core.fields.*;
import org.ozbema.soxtasan.core.fields.base.BaseField;
import org.ozbema.soxtasan.core.dto.FieldDTO;

public final class BaseParser {

    public static BaseField toFieldObject(FieldDTO fieldDTO) {
        FieldType fieldType = fieldDTO.getType();
        return switch (fieldType) {
            case FULL_NAME -> new FullNameField(fieldDTO);
            case FIRST_NAME -> new FirstNameField(fieldDTO);
            case LAST_NAME -> new LastNameField(fieldDTO);
            case PHONE_NUMBER -> new PhoneNumberField(fieldDTO);
            case EMAIL -> new EmailField(fieldDTO);
            case USERNAME -> new UsernameField(fieldDTO);
            case COUNTRY -> new CountryField(fieldDTO);
            case CITY -> new CityField(fieldDTO);
            case STREET -> new StreetField(fieldDTO);
            case ADDRESS -> new AddressField(fieldDTO);
            case GUID -> new GUIDField(fieldDTO);
            case ROW_NUMBER -> new RowNumberField(fieldDTO);
            case INTEGER -> new IntegerNumberField(fieldDTO);
            case DOUBLE -> new DoubleNumberField(fieldDTO);
            case IPV4_ADDRESS -> new IPv4Address(fieldDTO);
            case IPV6_ADDRESS -> new IPv6Address(fieldDTO);
            case MAC_ADDRESS -> new MACAddress(fieldDTO);
            case CREDIT_CARD -> new CreditCardField(fieldDTO);
            case ENUM -> new EnumField(fieldDTO);
        };
    }
}
