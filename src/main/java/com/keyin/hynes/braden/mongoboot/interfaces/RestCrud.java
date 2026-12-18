package com.keyin.hynes.braden.mongoboot.interfaces;
import java.util.List;
import org.bson.types.ObjectId;
public interface RestCrud<Entity> {
  List<Entity> getAll();
  Entity getOne(final ObjectId id);
  Entity add(final Entity entity);
  Entity edit(
    final ObjectId id,
    final Entity changes
  );
  void delete(final ObjectId id);
}