package androidx.lifecycle;

import androidx.lifecycle.a;
import androidx.lifecycle.g;
import java.lang.reflect.InvocationTargetException;

@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements i {
    private final Object a;
    private final a.C0024a b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.b = a.c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.i
    public void d(k kVar, g.b bVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.b.a(kVar, bVar, this.a);
    }
}
