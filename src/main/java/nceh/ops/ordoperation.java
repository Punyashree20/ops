package nceh.ops;

import java.util.List;

public interface ordoperation  {
  void addord();
  Order search(long id);
  List<Order> dislay();
}
