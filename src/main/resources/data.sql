INSERT INTO PRODUCT (
    PCODE,
    PRODUCT_NAME,
    PRODUCT_URL,
    IMAGE_FILE,
    MIN_PRICE,
    MAX_PRICE,
    PRICE_TREND_JSON,
    DETAIL_JSON
)   
SELECT
    CAST("PCODE" AS BIGINT),
    "상품명",
    "URL",
    "상품이미지",
    CAST(REPLACE("최저가", ',', '') AS INT),
    CAST(REPLACE("최고가", ',', '') AS INT),
    "가격추이",
    "상세정보_JSON"
FROM CSVREAD(
        'C:/data/product.csv',
        NULL,
        'charset=UTF-8 fieldSeparator=,'
     );
