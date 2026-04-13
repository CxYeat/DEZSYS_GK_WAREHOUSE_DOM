package warehouse.model;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "warehouse")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductData {

    @Id
	private String ID;

	private String warehouseID;
	private String productID;
	private String productName;
	private String productCategory;
	private double productQuantity;

	/**
	 * Methods
	 */
	@Override
	public String toString() {
		String info = String.format("Product Info: WarehouseID = %s, ProductID = %s, ProductName = %s, ProductCategory = %s, ProductQuantity = %4.1f",
			warehouseID, productID, productName, productCategory, productQuantity );
		return info;
	}
}
