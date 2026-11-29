package com.vk.sdk.k.i;

import com.vk.sdk.k.i.a;
import com.vk.sdk.k.i.b;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e extends c<JSONObject> {

    /* renamed from: i, reason: collision with root package name */
    private JSONObject f1560i;

    public static abstract class a extends a.c<e, JSONObject> {
    }

    public e(b.d dVar) {
        super(dVar);
    }

    @Override // com.vk.sdk.k.i.c
    protected boolean n() {
        if (!super.n()) {
            return false;
        }
        this.f1560i = p();
        return true;
    }

    public JSONObject p() {
        if (this.f1560i == null) {
            String strK = k();
            if (strK == null) {
                return null;
            }
            try {
                this.f1560i = new JSONObject(strK);
            } catch (Exception e) {
                this.f = e;
            }
        }
        return this.f1560i;
    }

    @Override // com.vk.sdk.k.i.c
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public JSONObject l() {
        return this.f1560i;
    }
}
