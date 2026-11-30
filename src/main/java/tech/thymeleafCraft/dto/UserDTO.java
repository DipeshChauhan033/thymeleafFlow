package tech.thymeleafCraft.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
	
	@Size(min = 4,max = 30, message = "Invalid Name Length")
	@NotBlank(message="Name can not be empty")
	private String name;
	@Size(min = 10,max = 12, message = "Invalid Mobile No. Length")
	@NotBlank(message="Mobile No. can not be empty")
	private String mobileNo;
}
