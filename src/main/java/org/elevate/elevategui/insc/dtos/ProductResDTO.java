package org.elevate.elevategui.insc.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

    public class ProductResDTO {

        private String id;
        private String tenantId;
        private String categoryId;
        private String name;
        private String description;
        private BigDecimal costPrice;
        private BigDecimal sellingPrice;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public ProductResDTO() {
        }

        public ProductResDTO(String id, String tenantId, String categoryId, String name, String description,
                             BigDecimal costPrice, BigDecimal sellingPrice, LocalDateTime createdAt, LocalDateTime updatedAt) {
            this.id = id;
            this.tenantId = tenantId;
            this.categoryId = categoryId;
            this.name = name;
            this.description = description;
            this.costPrice = costPrice;
            this.sellingPrice = sellingPrice;
            this.createdAt = createdAt;
            this.updatedAt = updatedAt;
        }
    }

