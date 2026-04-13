package warehouse.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Kennzeichnet die Klasse als MongoDB-Dokument.
 * 'collection' entspricht dem Tabellennamen in SQL.
 */
@Document(collection = "warehouse")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WarehouseData {

    @Id
    private Long warehouseID;

    private String warehouseName;

    private LocalDateTime timestamp;

    private Long warehousePostalCode;

    private String warehouseCity;

    private String warehouseCounty;

    private List<ProductData> productData;
}
