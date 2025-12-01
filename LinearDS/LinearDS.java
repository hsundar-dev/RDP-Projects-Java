import java.util.*;

public interface LinearDS extends Iterable<Integer> {
	public boolean add(int element);
	public boolean add(int position, int element);
	public boolean update(int extNum, int newNum);
	public boolean delete(int element);
	public void print();
	public Iterator<Integer> iterator();
}