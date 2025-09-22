package az.tarkhangurbanli.ecommerce.customer;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @NotBlank(message = "Street is required")
    @Schema(description = "Street name", example = "Main St")
    private String street;

    @NotBlank(message = "House number is required")
    @Schema(description = "House number", example = "123A")
    private String houseNumber;

    @NotBlank(message = "Zip code is required")
    @Schema(description = "ZIP code", example = "AZ1000")
    private String zipCode;

}
