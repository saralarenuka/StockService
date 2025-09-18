package com.api.model;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "stocks")
@EntityListeners(AuditingEntityListener.class)
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Integer sId;

    @Column(name = "name")
    @NotBlank(message = "Name is mandatory")
    private String name;

    @Column(name = "price")
    @NotNull(message = "Price cannot be null")
    @DecimalMin(value = "0.01", inclusive = true, message = "Price must be greater than 0")
    @DecimalMax(value = "10000.00", inclusive = true, message = "Price must be less than or equal to 10000")
    @Digits(integer = 6, fraction = 2, message = "Price must be a valid amount with up to 2 decimal places")
    private BigDecimal  price;

	/*
	 * @Column(name="u_id") private Integer uId;
	 */
    
    public Stock() {
        super();
    }

	public Stock(Integer sId, @NotBlank(message = "Name is mandatory") String name,
			@NotNull(message = "Price cannot be null") @DecimalMin(value = "0.01", inclusive = true, message = "Price must be greater than 0") @DecimalMax(value = "10000.00", inclusive = true, message = "Price must be less than or equal to 10000") @Digits(integer = 6, fraction = 2, message = "Price must be a valid amount with up to 2 decimal places") BigDecimal price) {
		super();
		this.sId = sId;
		this.name = name;
		this.price = price;
		
	}

	public Integer getsId() {
		return sId;
	}

	public void setsId(Integer sId) {
		this.sId = sId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	

	@Override
	public String toString() {
		return "Stock [sId=" + sId + ", name=" + name + ", price=" + price + "]";
	}

   
}
