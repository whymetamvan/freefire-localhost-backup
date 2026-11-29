package j.d.a.c.b.a;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.i;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.d;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class g extends a.AbstractC0120a<i, GoogleSignInOptions> {
    g() {
    }

    @Override // com.google.android.gms.common.api.a.e
    public final /* synthetic */ List a(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.emptyList() : googleSignInOptions.j();
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0120a
    public final /* synthetic */ a.f c(Context context, Looper looper, d dVar, GoogleSignInOptions googleSignInOptions, e.b bVar, e.c cVar) {
        return new i(context, looper, dVar, googleSignInOptions, bVar, cVar);
    }
}
