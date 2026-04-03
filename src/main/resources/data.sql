-- Categories
INSERT INTO categories (id, name, description) VALUES
(1, 'Thức ăn', 'Thức ăn cho chó mèo'),
(2, 'Vệ sinh', 'Sản phẩm vệ sinh cho thú cưng'),
(3, 'Phụ kiện', 'Phụ kiện cho thú cưng'),
(4, 'Đồ chơi', 'Đồ chơi cho chó mèo'),
(5, 'Nhà & Ổ', 'Nhà và đệm cho thú cưng'),
(6, 'Chăm sóc', 'Sản phẩm chăm sóc thú cưng');

-- Products
INSERT INTO products (id, name, category_id, brand, price, original_price, description, image, stock, rating, sold, active) VALUES
(1, 'Thức ăn hạt Royal Canin cho chó Adult', 1, 'Royal Canin', 450000, 520000, 'Thức ăn cao cấp dành cho chó trưởng thành, giàu dinh dưỡng', 'https://images.unsplash.com/photo-1601758124510-52d02ddb7cbd?w=400&h=400&fit=crop', 50, 4.8, 1234, true),
(2, 'Cát vệ sinh mèo Biokats Classic', 2, 'Biokats', 185000, 220000, 'Cát vệ sinh kháng khuẩn, khử mùi hiệu quả', 'https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?w=400&h=400&fit=crop', 120, 4.5, 892, true),
(3, 'Vòng cổ dạ quang cho thú cưng', 3, 'PawVerse', 89000, NULL, 'Vòng cổ dạ quang an toàn, dễ nhìn vào ban đêm', 'https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=400&h=400&fit=crop', 200, 4.6, 567, true),
(4, 'Đồ chơi cần câu cho mèo Feather Wand', 4, 'Catit', 125000, 155000, 'Đồ chơi lông vũ kích thích bản năng săn mồi của mèo', 'https://images.unsplash.com/photo-1573865526739-10659fec78a5?w=400&h=400&fit=crop', 80, 4.7, 430, true),
(5, 'Pate Whiskas cho mèo vị cá ngừ', 1, 'Whiskas', 25000, 30000, 'Thức ăn ướt bổ dưỡng cho mèo mọi lứa tuổi', 'https://images.unsplash.com/photo-1548802673-380ab8ebc7b7?w=400&h=400&fit=crop', 500, 4.3, 3210, true),
(6, 'Lồng vận chuyển thú cưng cao cấp', 5, 'PawVerse', 680000, 780000, 'Lồng vận chuyển chắc chắn, thông thoáng và tiện lợi', 'https://images.unsplash.com/photo-1425082661705-1834bfd09dca?w=400&h=400&fit=crop', 30, 4.9, 215, true),
(7, 'Shampoo cho chó Espree Natural', 6, 'Espree', 220000, NULL, 'Dầu gội thiên nhiên làm bóng mượt lông chó', 'https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?w=400&h=400&fit=crop', 90, 4.4, 678, true),
(8, 'Bát ăn inox đôi cho thú cưng', 3, 'PawVerse', 135000, 160000, 'Bộ bát đôi inox không gỉ, dễ vệ sinh', 'https://images.unsplash.com/photo-1537151625747-768eb6cf92b2?w=400&h=400&fit=crop', 0, 4.6, 892, true),
(9, 'Hạt Hills Science Diet cho mèo', 1, 'Hills', 580000, 650000, 'Thức ăn khoa học dành riêng cho mèo nhà', 'https://images.unsplash.com/photo-1592194996308-7b43878e84a6?w=400&h=400&fit=crop', 60, 4.8, 445, true),
(10, 'Đệm nằm cho chó mèo siêu êm', 5, 'PawVerse', 320000, NULL, 'Đệm lót siêu mềm mại, giữ ấm tốt cho thú cưng', 'https://images.unsplash.com/photo-1601758228041-f3b2795255f1?w=400&h=400&fit=crop', 45, 4.7, 321, true),
(11, 'Dây dắt chó phản quang', 3, 'Ruffwear', 175000, 210000, 'Dây dắt chó phản quang an toàn, chịu lực cao', 'https://images.unsplash.com/photo-1561037404-61cd46aa615b?w=400&h=400&fit=crop', 110, 4.5, 543, true),
(12, 'Snack thưởng chó Pedigree Dentastix', 1, 'Pedigree', 75000, 85000, 'Snack giúp làm sạch răng và thơm miệng cho chó', 'https://images.unsplash.com/photo-1583511666372-62fc211f8377?w=400&h=400&fit=crop', 300, 4.4, 1876, true);

-- Sample User (password: 'password' encoded with BCrypt)
INSERT INTO users (id, username, password, full_name, email, phone, role, active, created_at, updated_at) VALUES
(1, 'admin', '$2a$10$N9qo8uLOaR.aE7XGPIYW.u.YkY9ctFqD5XgZ8HLnQ5XV8K2QF1LyG', 'Administrator', 'admin@pawverse.vn', '0901234567', 'ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'user', '$2a$10$N9qo8uLOaR.aE7XGPIYW.u.YkY9ctFqD5XgZ8HLnQ5XV8K2QF1LyG', 'Test User', 'user@pawverse.vn', '0912345678', 'USER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
