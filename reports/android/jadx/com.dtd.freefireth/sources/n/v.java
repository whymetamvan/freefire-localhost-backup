package n;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface v extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    y d();

    void flush();

    void h(b bVar, long j2);
}
