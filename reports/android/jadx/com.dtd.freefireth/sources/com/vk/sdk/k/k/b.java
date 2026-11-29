package com.vk.sdk.k.k;

import java.lang.reflect.Array;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class b {
    private static Object a(JSONArray jSONArray, Class cls) throws JSONException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objNewInstance = Array.newInstance(cls.getComponentType(), jSONArray.length());
        Class<?> componentType = cls.getComponentType();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                Object objOpt = jSONArray.opt(i2);
                if (g.class.isAssignableFrom(componentType) && (objOpt instanceof JSONObject)) {
                    objOpt = ((g) componentType.newInstance()).c((JSONObject) objOpt);
                }
                Array.set(objNewInstance, i2, objOpt);
            } catch (IllegalAccessException e) {
                throw new JSONException(e.getMessage());
            } catch (IllegalArgumentException e2) {
                throw new JSONException(e2.getMessage());
            } catch (InstantiationException e3) {
                throw new JSONException(e3.getMessage());
            }
        }
        return objNewInstance;
    }

    public static boolean b(JSONObject jSONObject, String str) {
        return jSONObject != null && jSONObject.optInt(str, 0) == 1;
    }

    public static int c(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.optInt(str, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T d(T r10, org.json.JSONObject r11) throws java.lang.IllegalAccessException, org.json.JSONException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.ArrayIndexOutOfBoundsException, java.lang.IllegalArgumentException, java.lang.NegativeArraySizeException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.sdk.k.k.b.d(java.lang.Object, org.json.JSONObject):java.lang.Object");
    }
}
