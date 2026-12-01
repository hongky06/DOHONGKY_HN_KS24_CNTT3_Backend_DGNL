-- F2. Số phim và số vé theo thể loại (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
SELECT m.genre,
       COUNT(*) AS so_phim,
       COALESCE((
           SELECT SUM(b.quantity)
           FROM bookings b
           JOIN showtimes s ON s.id = b.showtime_id
           JOIN movies movie ON movie.id = s.movie_id
           WHERE movie.genre = m.genre
             AND b.status = 'CONFIRMED'
       ), 0) AS so_ve
FROM movies m
GROUP BY m.genre
ORDER BY so_ve DESC, m.genre ASC;