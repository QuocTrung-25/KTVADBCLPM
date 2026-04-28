package a_Introductory;

public class Vector2D {
	public Integer x, y;
	
	Vector2D(Integer x, Integer y) {
		this.x = x;
		this.y = y;
	}
	
	/* Construct Vector2D from two points */
	Vector2D(Point p1, Point p2) {
		this.x = p2.x - p1.x;
		this.y = p2.y - p1.y;
	}
	
	/**
	 * Tính tích vô hướng (Dot Product)
	 * Công thức đúng: (x1 * x2) + (y1 * y2)
	 */
	public int dotProduct(Vector2D v) {
		// LỖI CŨ: Bạn viết (x * v.x) + (y * v.x) -> sai biến y
		return (x * v.x) + (y * v.y);
	}
	
	/**
	 * Kiểm tra hai vector có vuông góc không
	 * Công thức đúng: Tích vô hướng phải bằng 0
	 */
	public boolean isOrthogonalTo(Vector2D v) {
		// LỖI CŨ: Bạn để là == -1 là sai hoàn toàn lý thuyết
		return dotProduct(v) == 0;
	}
}