package edu.luc.etl.cs313.android.shapes.model;

/**
 * A shape visitor for calculating the bounding box, that is, the smallest
 * rectangle containing the shape. The resulting bounding box is returned as a
 * rectangle at a specific location.
 */
public class BoundingBox implements Visitor<Location> {

	// TODO entirely your job (except onCircle)

	@Override
	public Location onCircle(final Circle c) {
		final int radius = c.getRadius();
		return new Location(-radius, -radius, new Rectangle(2 * radius, 2 * radius));
	}

	@Override
	public Location onFill(final Fill f) {
		return f.getShape().accept(this);
	}

	@Override
	public Location onGroup(final Group g) {
		int minx = (int) Double.POSITIVE_INFINITY;
		int miny = (int) Double.POSITIVE_INFINITY;
		int maxX = 0;
		int maxY = 0;
		for(Shape s : g.getShapes()){//Calculate maximum dimensions to embody all shapes from Group
			if(s.accept(this).getX() < minx)
				minx = s.accept(this).getX();
			if(s.accept(this).getY() < miny)
				miny = s.accept(this).getY();
			if(s.accept(this).getX() + ((Rectangle) (s.accept(this).getShape())).getWidth() > maxX)
				maxX = s.accept(this).getX() + ((Rectangle) (s.accept(this).getShape())).getWidth();
			if(s.accept(this).getY() + ((Rectangle) (s.accept(this).getShape())).getHeight() > maxY)
				maxY = s.accept(this).getY() + ((Rectangle) (s.accept(this).getShape())).getHeight();

		}
		return new Location(minx, miny, new Rectangle(maxX - minx, maxY - miny));
	}

	@Override
	public Location onLocation(final Location l) {

		return new Location(l.getX()+l.getShape().accept(this).getX(), l.getY()+l.getShape().accept(this).getY(), (Rectangle)(l.getShape().accept(this)).getShape());
	}

	@Override
	public Location onRectangle(final Rectangle r) {
		return new Location(0, 0, r);
	}

	@Override
	public Location onStrokeColor(final StrokeColor c) {
		return c.getShape().accept(this);
	}

	@Override
	public Location onOutline(final Outline o) {
		return o.getShape().accept(this);
	}

	@Override
	public Location onPolygon(final Polygon s) {
		int minx = (int) Double.POSITIVE_INFINITY;
		int miny = (int) Double.POSITIVE_INFINITY;
		int maxX = 0;
		int maxY = 0;
		for (Point p : s.getPoints()) {
			if(p.getX() < minx)
				minx = p.getX();
			if(p.getY() < miny)
				miny = p.getY();
			if(p.getX() > maxX)
				maxX = p.getX();
			if(p.getY() > maxY)
				maxY = p.getY();
		}
		return new Location(minx, miny, new Rectangle(maxX - minx, maxY - miny));
	}
}
