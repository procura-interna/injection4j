package pt.procurainterna.injection4j.provider;

import pt.procurainterna.injection4j.context.Context;

public interface Provider {

  <T> T provide(Context context, Class<T> type);

}
