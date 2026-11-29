package com.garena.sdkunity;

import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;
import com.beetalk.sdk.account.MigrateGuestActivity;
import com.beetalk.sdk.account.b;
import com.beetalk.sdk.c;
import com.beetalk.sdk.g;
import com.beetalk.sdk.i;
import com.beetalk.sdk.l;
import com.beetalk.sdk.p;
import com.beetalk.sdk.q;
import java.util.List;

/* loaded from: classes.dex */
public class Login implements g.n {
    private final String UnityOnLogin = "OnLogin";
    private String onSessionProcessedCallback;
    SdkUnity sdkUnity;

    public class LoginRsp {
        public String accessToken;
        public int errCode;
        public int mainPlatform;
        public String openID;
        public int platform;

        public LoginRsp() {
        }
    }

    private static class SAFResult {
        public String msg;
        public int result;

        private SAFResult() {
        }
    }

    public Login(SdkUnity sdkUnity) {
        this.sdkUnity = sdkUnity;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x000d, B:6:0x0013, B:7:0x001f, B:8:0x0022), top: B:14:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onAutosaveGuestResult(int r3, android.content.Intent r4) {
        /*
            java.lang.String r3 = "KEY_SAF_PERMISSION_RET"
            com.garena.sdkunity.Login$SAFResult r0 = new com.garena.sdkunity.Login$SAFResult
            r1 = 0
            r0.<init>()
            r1 = 3
            r0.result = r1
            if (r4 == 0) goto L22
            boolean r2 = r4.hasExtra(r3)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L22
            int r3 = r4.getIntExtra(r3, r1)     // Catch: java.lang.Throwable -> L27
            r0.result = r3     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "KEY_SAF_EXCEPTION"
            java.lang.String r3 = r4.getStringExtra(r3)     // Catch: java.lang.Throwable -> L27
        L1f:
            r0.msg = r3     // Catch: java.lang.Throwable -> L27
            goto L41
        L22:
            r0.result = r1     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "autosave returned null"
            goto L1f
        L27:
            r3 = move-exception
            r0.result = r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = "autosave exception: "
            r4.append(r1)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.msg = r3
        L41:
            com.garena.sdkunity.UnityMessgae r3 = com.garena.sdkunity.UnityMessgae.getInstance()
            java.lang.String r4 = "OnAutosaveGuestResult"
            r3.sendToUnity(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.sdkunity.Login.onAutosaveGuestResult(int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x000d, B:6:0x0013, B:7:0x001f, B:8:0x0022), top: B:14:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onBackupGuestResult(int r3, android.content.Intent r4) {
        /*
            java.lang.String r3 = "KEY_SAF_PERMISSION_RET"
            com.garena.sdkunity.Login$SAFResult r0 = new com.garena.sdkunity.Login$SAFResult
            r1 = 0
            r0.<init>()
            r1 = 3
            r0.result = r1
            if (r4 == 0) goto L22
            boolean r2 = r4.hasExtra(r3)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L22
            int r3 = r4.getIntExtra(r3, r1)     // Catch: java.lang.Throwable -> L27
            r0.result = r3     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "KEY_SAF_EXCEPTION"
            java.lang.String r3 = r4.getStringExtra(r3)     // Catch: java.lang.Throwable -> L27
        L1f:
            r0.msg = r3     // Catch: java.lang.Throwable -> L27
            goto L41
        L22:
            r0.result = r1     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "backup returned null"
            goto L1f
        L27:
            r3 = move-exception
            r0.result = r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = "backup exception: "
            r4.append(r1)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.msg = r3
        L41:
            com.garena.sdkunity.UnityMessgae r3 = com.garena.sdkunity.UnityMessgae.getInstance()
            java.lang.String r4 = "OnBackupGuestResult"
            r3.sendToUnity(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.sdkunity.Login.onBackupGuestResult(int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x000d, B:6:0x0013, B:7:0x001f, B:8:0x0022), top: B:14:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onMigrateGuestResult(int r3, android.content.Intent r4) {
        /*
            java.lang.String r3 = "KEY_SAF_PERMISSION_RET"
            com.garena.sdkunity.Login$SAFResult r0 = new com.garena.sdkunity.Login$SAFResult
            r1 = 0
            r0.<init>()
            r1 = 3
            r0.result = r1
            if (r4 == 0) goto L22
            boolean r2 = r4.hasExtra(r3)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L22
            int r3 = r4.getIntExtra(r3, r1)     // Catch: java.lang.Throwable -> L27
            r0.result = r3     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "KEY_SAF_EXCEPTION"
            java.lang.String r3 = r4.getStringExtra(r3)     // Catch: java.lang.Throwable -> L27
        L1f:
            r0.msg = r3     // Catch: java.lang.Throwable -> L27
            goto L41
        L22:
            r0.result = r1     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "migrate returned null"
            goto L1f
        L27:
            r3 = move-exception
            r0.result = r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = "migrate exception: "
            r4.append(r1)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.msg = r3
        L41:
            com.garena.sdkunity.UnityMessgae r3 = com.garena.sdkunity.UnityMessgae.getInstance()
            java.lang.String r4 = "OnMigrateGuestResult"
            r3.sendToUnity(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.sdkunity.Login.onMigrateGuestResult(int, android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:4:0x000d, B:6:0x0013, B:7:0x001f, B:8:0x0022), top: B:14:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void onResetGuestResult(int r3, android.content.Intent r4) {
        /*
            java.lang.String r3 = "KEY_SAF_PERMISSION_RET"
            com.garena.sdkunity.Login$SAFResult r0 = new com.garena.sdkunity.Login$SAFResult
            r1 = 0
            r0.<init>()
            r1 = 3
            r0.result = r1
            if (r4 == 0) goto L22
            boolean r2 = r4.hasExtra(r3)     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L22
            int r3 = r4.getIntExtra(r3, r1)     // Catch: java.lang.Throwable -> L27
            r0.result = r3     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "KEY_SAF_EXCEPTION"
            java.lang.String r3 = r4.getStringExtra(r3)     // Catch: java.lang.Throwable -> L27
        L1f:
            r0.msg = r3     // Catch: java.lang.Throwable -> L27
            goto L41
        L22:
            r0.result = r1     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "reset returned null"
            goto L1f
        L27:
            r3 = move-exception
            r0.result = r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = "reset exception: "
            r4.append(r1)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.msg = r3
        L41:
            com.garena.sdkunity.UnityMessgae r3 = com.garena.sdkunity.UnityMessgae.getInstance()
            java.lang.String r4 = "OnResetGuestResult"
            r3.sendToUnity(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.garena.sdkunity.Login.onResetGuestResult(int, android.content.Intent):void");
    }

    private static boolean stringIsNullOrEmpty(String str) {
        return str == null || str.length() <= 0;
    }

    public void autosaveGuest() {
        b.a(SdkUnity.getGameActivity());
    }

    public void backupGuest() {
        b.b(SdkUnity.getGameActivity());
    }

    public int getLoginRecord() {
        if (i.y(SdkUnity.getGameActivity())) {
            return g.y().D().intValue();
        }
        return 0;
    }

    public void login(int i2, boolean z) {
        g.o oVar;
        Integer num;
        this.onSessionProcessedCallback = "OnLogin";
        if (!z) {
            g.l lVar = new g.l(SdkUnity.getGameActivity());
            lVar.b(SdkUnity.appId);
            lVar.c(SdkUnity.appKey);
            lVar.d(c.LEGACY_ENABLED);
            if (i2 != 1) {
                if (i2 == 8) {
                    lVar.f(g.o.GOOGLE);
                    num = p.f;
                } else if (i2 == 11) {
                    lVar.f(g.o.TWITTER);
                    num = p.f507g;
                } else if (i2 == 3) {
                    lVar.f(g.o.FACEBOOK);
                    num = p.d;
                } else if (i2 != 4) {
                    if (i2 == 5) {
                        lVar.f(g.o.VK);
                        num = p.e;
                    }
                    i.B(lVar.a());
                } else {
                    oVar = g.o.GUEST;
                }
                lVar.e(num.intValue());
                i.B(lVar.a());
            } else {
                oVar = g.o.GARENA;
            }
            lVar.f(oVar);
            i.B(lVar.a());
        }
        i.E(SdkUnity.getGameActivity(), this);
    }

    public void logout() {
        SdkUnity.getGameActivity().runOnUiThread(new Runnable() { // from class: com.garena.sdkunity.Login.1
            @Override // java.lang.Runnable
            public void run() {
                g.n();
            }
        });
    }

    public void migrateGuest() {
        b.c(SdkUnity.getGameActivity());
    }

    public boolean needGuestBackup() {
        return (stringIsNullOrEmpty(i.x()) || stringIsNullOrEmpty(i.w())) ? false : true;
    }

    public boolean needGuestMigration() {
        return stringIsNullOrEmpty(i.x()) || stringIsNullOrEmpty(i.w());
    }

    @Override // com.beetalk.sdk.g.n
    public void onSessionProcessed(g gVar, Exception exc) {
        if (gVar.G() == q.OPENING) {
            SdkUnity.Log("opening new session");
            return;
        }
        if (exc != null) {
            Toast.makeText(SdkUnity.getGameActivity(), "Exception" + exc.getMessage(), 0).show();
            return;
        }
        LoginRsp loginRsp = new LoginRsp();
        if (gVar.G() == q.TOKEN_AVAILABLE) {
            SdkUnity.Log("Login Success. Game can send the token to game server");
            loginRsp.openID = gVar.C();
            loginRsp.accessToken = gVar.I().b();
            SdkUnity.Log("session.getPlatform(): " + gVar.D());
            SdkUnity.Log("session.getTokenValue().getTokenProvider(): " + gVar.I().h().name() + "/" + gVar.I().h().c());
            StringBuilder sb = new StringBuilder();
            sb.append("session.getTokenValue().getMainPlatform(): ");
            sb.append(gVar.I().e());
            SdkUnity.Log(sb.toString());
            loginRsp.platform = gVar.D().intValue();
            loginRsp.mainPlatform = gVar.I().e();
        } else if (gVar.G() == q.CLOSED_WITH_ERROR || gVar.G() == q.CLOSED) {
            Log.e(Const.LogTag, "Login fail");
            loginRsp.errCode = gVar.z();
        } else {
            Log.e(Const.LogTag, "unprocess seesion status: " + gVar.G().toString());
        }
        UnityMessgae.getInstance().sendToUnity(this.onSessionProcessedCallback, loginRsp);
    }

    public void resetGuest() {
        b.d(SdkUnity.getGameActivity());
    }

    public void setGoogleClientID(String str) {
        l.n(str);
    }

    public boolean supportGuestBackup() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public boolean supportGuestMigration() {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        try {
            List<ResolveInfo> listQueryIntentActivities = SdkUnity.getGameActivity().getPackageManager().queryIntentActivities(MigrateGuestActivity.g(), 0);
            if (listQueryIntentActivities != null) {
                return listQueryIntentActivities.size() > 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
