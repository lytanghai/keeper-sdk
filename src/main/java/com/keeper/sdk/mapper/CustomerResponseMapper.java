package com.keeper.sdk.mapper;

import com.keeper.sdk.dto.response.json.CustomerResponse;
import com.keeper.sdk.dto.response.xml.FcCustomerBasedDto;
import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerResponseMapper {


    CustomerResponse toCoreCreateCustomerResponse(FcCustomerBasedDto.CustomerFullDto source);

    CustomerResponse.CustomerPersonalData mapCustomerPersonal(FcCustomerBasedDto.CustomerPersonalDto customerPersonal);

}