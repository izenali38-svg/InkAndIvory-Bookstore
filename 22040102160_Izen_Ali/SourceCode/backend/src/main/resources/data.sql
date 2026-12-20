INSERT INTO products(name,description,category,price,stock,color)
SELECT v.name,v.description,v.category,v.price,v.stock,v.color
FROM (VALUES
 ('The Midnight Atlas','A paperback adventure through forgotten cities and hidden maps.','Fiction',249.90,30,'#26394F'),
 ('Letters from the Coast','A reflective novel about friendship, distance and second chances.','Fiction',219.90,18,'#9A6545'),
 ('The Art of Noticing','Small daily exercises for creativity and mindful observation.','Self-development',269.90,24,'#51634A'),
 ('Orbit of Ideas','An accessible introduction to space, stars and the solar system.','Science',329.90,15,'#57496D'),
 ('Pages of the Ottoman City','An illustrated introduction to the history of urban Istanbul.','History',349.90,20,'#7C443B'),
 ('Little Lantern Adventures','A charming illustrated story for young readers.','Children',179.90,12,'#387A83')
) AS v(name,description,category,price,stock,color)
WHERE NOT EXISTS (SELECT 1 FROM products);
