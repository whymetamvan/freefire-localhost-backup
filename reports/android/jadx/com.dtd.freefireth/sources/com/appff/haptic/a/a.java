package com.appff.haptic.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import com.appff.haptic.base.Utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a extends com.appff.haptic.base.d {
    public static AtomicInteger a = new AtomicInteger();
    private static final String b = "PatternHeImpl";
    private final Vibrator c;
    private final boolean d = false;
    private Class<?> e;

    @SuppressLint({"PrivateApi"})
    public a(Context context) {
        this.c = (Vibrator) context.getSystemService("vibrator");
        try {
            this.e = Class.forName("android.os.RichTapVibrationEffect");
        } catch (ClassNotFoundException unused) {
            Log.i(b, "failed to reflect class: ...VibrationEffect!");
        }
        if (this.e == null) {
            try {
                this.e = Class.forName("android.os.VibrationEffect");
            } catch (ClassNotFoundException unused2) {
                Log.i(b, "failed to reflect class: \"android.os.VibrationEffect\"!");
            }
        }
    }

    private boolean b(int i2, int i3, int i4) {
        String str;
        if (i2 >= 22) {
            if (i2 == 22) {
                if (i4 != 1) {
                    str = "rt version is " + String.format("%x", Integer.valueOf(i2)) + " can not support he version: " + i4;
                }
            } else if (i2 == 23 && i4 != 1 && i4 != 2) {
                return false;
            }
            return true;
        }
        str = "can not support he in rt version:" + String.format("%x02", Integer.valueOf(i2));
        Log.e(b, str);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c6, code lost:
    
        r0 = "intensity or frequency must between 0 and 100";
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.b, r0);
        r13 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d4, code lost:
    
        r14 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int[] b(java.lang.String r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.a.a.b(java.lang.String):int[]");
    }

    private boolean c(int i2, int i3, int i4) {
        return i2 >= i3 && i2 <= i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x026a, code lost:
    
        r21 = r0;
        r30 = r3;
        r4 = r25;
        android.util.Log.e(com.appff.haptic.a.a.b, "intensity or frequency must between 0 and 100");
        r12 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0289, code lost:
    
        r13 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x028b, code lost:
    
        r9 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.appff.haptic.a.e[] c(java.lang.String r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.a.a.c(java.lang.String):com.appff.haptic.a.e[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
    
        android.util.Log.e(com.appff.haptic.a.a.b, "haven't get type value");
     */
    @Override // com.appff.haptic.base.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(java.lang.String r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appff.haptic.a.a.a(java.lang.String):int");
    }

    @Override // com.appff.haptic.base.d
    public void a() {
        a(0, 0, 0);
    }

    @Override // com.appff.haptic.base.d
    public void a(int i2) {
        a(-1, -1, i2);
    }

    @Override // com.appff.haptic.base.d
    public void a(int i2, int i3, int i4) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Class<?> cls = this.e;
                Class<?> cls2 = Integer.TYPE;
                this.c.vibrate((VibrationEffect) cls.getMethod("createPatternHeParameter", cls2, cls2, cls2).invoke(null, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
            } else {
                Log.e(b, "The system apk is low than 26,does not support rt!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.w(b, "The system doesn't integrate rt software");
        }
    }

    @Override // com.appff.haptic.base.d
    public void a(File file, int i2, int i3, int i4, int i5) throws JSONException, NoSuchMethodException, IOException, SecurityException {
        if (Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            Log.d(b, "looper:" + i2 + " interval:" + i3 + " amplitude:" + i4 + " freq:" + i5);
            StringBuilder sb = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            a(sb.toString(), i2, i3, i4, i5);
        }
    }

    @Override // com.appff.haptic.base.d
    public void a(String str, int i2, int i3, int i4, int i5) throws JSONException, NoSuchMethodException, SecurityException {
        int i6;
        String str2;
        int i7 = Build.VERSION.SDK_INT;
        if (this.c == null) {
            str2 = "Please call the init method";
        } else {
            Log.d(b, "play new he api applyPatternHeWithString(String patternString, int loop,int interval,int amplitude,int freq)");
            if (i2 >= 1) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    boolean zIsNonFFVersionInFramework = Utils.isNonFFVersionInFramework();
                    if (zIsNonFFVersionInFramework) {
                        i6 = 0;
                    } else {
                        int i8 = jSONObject.getJSONObject(Utils.HE_META_DATA_KEY).getInt(Utils.HE_VERSION_KEY);
                        int majorVersion = Utils.getMajorVersion();
                        if (!b(majorVersion, Utils.getMinorVersion(), i8)) {
                            Log.e(b, "rt version check failed, MajorVersion:" + String.format("%x02", Integer.valueOf(majorVersion)) + " heVersion:" + i8);
                            return;
                        }
                        i6 = i8;
                    }
                    if (i6 == 1) {
                        int[] iArrB = b(str);
                        if (iArrB == null) {
                            Log.e(b, "serialize he failed!! ,heVersion:" + i6);
                            return;
                        }
                        int length = iArrB.length;
                        try {
                            if (i7 < 26) {
                                Log.e(b, "The system is low than 26,does not support rt!!");
                                return;
                            }
                            Class<?> cls = this.e;
                            Class<?> cls2 = Integer.TYPE;
                            Method method = cls.getMethod("createPatternHeWithParam", int[].class, cls2, cls2, cls2, cls2);
                            if (!zIsNonFFVersionInFramework) {
                                int[] iArr = new int[length + 1];
                                iArr[0] = i6;
                                System.arraycopy(iArrB, 0, iArr, 1, iArrB.length);
                                iArrB = iArr;
                            }
                            this.c.vibrate((VibrationEffect) method.invoke(null, iArrB, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.w(b, "for createPatternHe, The system doesn't integrate rt software");
                            return;
                        }
                    }
                    if (i6 != 2) {
                        Log.e(b, "unsupport he version heVersion:" + i6);
                        return;
                    }
                    e[] eVarArrC = c(str);
                    if (eVarArrC != null && eVarArrC.length != 0) {
                        int[] iArrA = a(2, i6, eVarArrC.length, Process.myPid(), a.getAndIncrement(), 0, eVarArrC);
                        try {
                            if (i7 >= 26) {
                                Class<?> cls3 = this.e;
                                Class<?> cls4 = Integer.TYPE;
                                this.c.vibrate((VibrationEffect) cls3.getMethod("createPatternHeWithParam", int[].class, cls4, cls4, cls4, cls4).invoke(null, iArrA, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
                            } else {
                                Log.e(b, "The system is low than 26,does not support rt!!");
                            }
                            return;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            Log.w(b, "for createPatternHe, The system doesn't integrate rt software");
                            return;
                        }
                    }
                    Log.e(b, "serialize he failed!!, heVersion:" + i6);
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
                e3.printStackTrace();
                return;
            }
            str2 = "The minimum count of loop pattern is 1";
        }
        Log.e(b, str2);
    }

    int[] a(int i2, int i3, int i4, int i5, int i6, int i7, e[] eVarArr) {
        int iB = 0;
        for (e eVar : eVarArr) {
            iB += eVar.b();
        }
        int length = 5;
        int[] iArr = new int[iB + 5];
        Arrays.fill(iArr, 0);
        iArr[0] = i2;
        iArr[1] = i3;
        iArr[2] = i5;
        iArr[3] = i6;
        iArr[4] = (i4 & 65535) | iArr[4];
        iArr[4] = ((eVarArr.length << 16) & (-65536)) | iArr[4];
        for (e eVar2 : eVarArr) {
            int[] iArrA = eVar2.a(i7);
            System.arraycopy(iArrA, 0, iArr, length, iArrA.length);
            length += iArrA.length;
            i7++;
        }
        return iArr;
    }

    @Override // com.appff.haptic.base.d
    public void b(int i2) {
        a(i2, -1, -1);
    }

    @Override // com.appff.haptic.base.d
    public void b(int i2, int i3) {
        int[] iArrA = new g(Utils.TRANSIENT_EVENT, 0, 0, i2, i3).a();
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Class<?> cls = this.e;
                Class<?> cls2 = Integer.TYPE;
                this.c.vibrate((VibrationEffect) cls.getMethod("createPatternHeWithParam", int[].class, cls2, cls2, cls2, cls2).invoke(null, iArrA, 1, 0, Integer.valueOf(Utils.MAX_STRENGTH_VALUE), 0));
            } else {
                Log.e(b, "The system is low than 26,does not support rt!!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.w(b, "The system doesn't integrate rt software");
        }
    }

    @Override // com.appff.haptic.base.d
    public void b(File file, int i2, int i3, int i4, int i5) throws JSONException, IOException {
        if (Utils.validatePath(file.getPath(), Utils.SUFFIX_HE)) {
            Log.d(b, "looper:" + i2 + " interval:" + i3 + " amplitude:" + i4 + " freq:" + i5);
            StringBuilder sb = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            b(sb.toString(), i2, i3, i4, i5);
        }
    }

    @Override // com.appff.haptic.base.d
    public void b(String str, int i2, int i3, int i4, int i5) throws JSONException {
        int i6;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        String str2;
        if (this.c == null) {
            str2 = "Please call the init method";
        } else {
            Log.d(b, "play new he api, applyPatternHeWithStringOn No FF");
            if (i2 >= 1) {
                try {
                    JSONArray jSONArray = new JSONObject(str).getJSONArray(Utils.PATTERN_KEY_PATTERN);
                    int iMin = Math.min(jSONArray.length(), 16);
                    int i7 = iMin * 2;
                    long[] jArr2 = new long[i7];
                    int[] iArr3 = new int[i7];
                    Arrays.fill(iArr3, 0);
                    int i8 = 0;
                    int i9 = 0;
                    int i10 = 0;
                    while (true) {
                        if (i8 >= iMin) {
                            i6 = i7;
                            jArr = jArr2;
                            iArr = iArr3;
                            break;
                        }
                        JSONObject jSONObject = jSONArray.getJSONObject(i8).getJSONObject(Utils.EVENT_KEY_EVENT);
                        String string = jSONObject.getString(Utils.EVENT_KEY_HE_TYPE);
                        JSONArray jSONArray2 = jSONArray;
                        int i11 = iMin;
                        if (!TextUtils.equals(Utils.EVENT_TYPE_HE_CONTINUOUS_NAME, string)) {
                            i6 = i7;
                            jArr = jArr2;
                            if (!TextUtils.equals(Utils.EVENT_TYPE_HE_TRANSIENT_NAME, string)) {
                                iArr = iArr3;
                                Log.e(b, "haven't get type value");
                                break;
                            }
                            int i12 = i8 * 2;
                            jArr[i12] = (jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME) - i9) - i10;
                            if (jArr[i12] < 0) {
                                jArr[i12] = 50;
                            }
                            iArr3[i12] = 0;
                            JSONObject jSONObject2 = jSONObject.getJSONObject(Utils.EVENT_KEY_HE_PARAMETERS);
                            int i13 = jSONObject2.getInt(Utils.EVENT_KEY_HE_INTENSITY);
                            int iA = com.appff.haptic.base.d.a(i13, jSONObject2.getInt(Utils.EVENT_KEY_HE_FREQUENCY));
                            int i14 = i12 + 1;
                            jArr[i14] = iA;
                            double d = i4;
                            Double.isNaN(d);
                            iArr2 = iArr3;
                            double d2 = i13;
                            Double.isNaN(d2);
                            iArr2[i14] = Math.max(1, Math.min((int) (((d * 1.0d) * d2) / 100.0d), Utils.MAX_STRENGTH_VALUE));
                            i10 = iA;
                            i9 = jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME);
                        } else {
                            int i15 = i8 * 2;
                            jArr2[i15] = (jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME) - i9) - i10;
                            if (jArr2[i15] < 0) {
                                jArr2[i15] = 50;
                            }
                            iArr3[i15] = 0;
                            int i16 = jSONObject.getInt(Utils.EVENT_KEY_DURATION);
                            if (i16 > 50 && i16 < 100) {
                                i16 = 50;
                            } else if (i16 > 100) {
                                i16 -= 50;
                            }
                            int i17 = i15 + 1;
                            i6 = i7;
                            jArr2[i17] = i16;
                            JSONObject jSONObject3 = jSONObject.getJSONObject(Utils.EVENT_KEY_HE_PARAMETERS);
                            JSONArray jSONArray3 = jSONObject3.getJSONArray(Utils.EVENT_KEY_HE_CURVE);
                            int i18 = i16;
                            jArr = jArr2;
                            int iMax = Math.max(Math.min((int) (jSONArray3.getJSONObject(1).getDouble(Utils.EVENT_KEY_HE_INTENSITY) * 255.0d), Utils.MAX_STRENGTH_VALUE), Math.min((int) (jSONArray3.getJSONObject(2).getDouble(Utils.EVENT_KEY_HE_INTENSITY) * 255.0d), Utils.MAX_STRENGTH_VALUE));
                            int i19 = jSONObject3.getInt(Utils.EVENT_KEY_HE_INTENSITY);
                            int i20 = jSONObject3.getInt(Utils.EVENT_KEY_HE_FREQUENCY);
                            double d3 = i19;
                            Double.isNaN(d3);
                            double d4 = iMax;
                            Double.isNaN(d4);
                            double d5 = d4 * (d3 / 100.0d);
                            double d6 = i4;
                            Double.isNaN(d6);
                            int iMax2 = Math.max(1, (int) ((d5 * d6) / 255.0d));
                            if (i20 < 30) {
                                iMax2 = 0;
                            }
                            iArr3[i17] = iMax2;
                            i9 = jSONObject.getInt(Utils.EVENT_KEY_RELATIVE_TIME);
                            iArr2 = iArr3;
                            i10 = i18;
                        }
                        i8++;
                        jSONArray = jSONArray2;
                        iArr3 = iArr2;
                        i7 = i6;
                        iMin = i11;
                        jArr2 = jArr;
                    }
                    Log.d(b, "times:" + Arrays.toString(jArr));
                    int i21 = i6;
                    int i22 = 0;
                    for (int i23 = 0; i23 < i21; i23++) {
                        i22 = (int) (i22 + jArr[i23]);
                    }
                    if (i22 > 30000) {
                        Log.e(b, "Pattern's duration is less than 30000");
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        this.c.vibrate(VibrationEffect.createWaveform(jArr, iArr, -1));
                        return;
                    } else {
                        this.c.vibrate(jArr, -1);
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            str2 = "The minimum count of loop pattern is 1";
        }
        Log.e(b, str2);
    }

    @Override // com.appff.haptic.base.d
    public void c(int i2) {
        a(-1, i2, -1);
    }
}
