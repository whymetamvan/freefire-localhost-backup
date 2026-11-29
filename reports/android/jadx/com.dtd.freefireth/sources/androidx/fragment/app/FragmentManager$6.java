package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.g;

/* loaded from: classes.dex */
class FragmentManager$6 implements androidx.lifecycle.i {
    final /* synthetic */ String a;
    final /* synthetic */ s b;
    final /* synthetic */ androidx.lifecycle.g c;
    final /* synthetic */ n d;

    @Override // androidx.lifecycle.i
    public void d(androidx.lifecycle.k kVar, g.b bVar) {
        Bundle bundle;
        if (bVar == g.b.ON_START && (bundle = (Bundle) this.d.f402j.get(this.a)) != null) {
            this.b.a(this.a, bundle);
            this.d.r(this.a);
        }
        if (bVar == g.b.ON_DESTROY) {
            this.c.c(this);
            this.d.f403k.remove(this.a);
        }
    }
}
