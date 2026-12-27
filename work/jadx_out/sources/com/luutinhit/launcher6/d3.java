package com.luutinhit.launcher6;

import android.app.ActivityOptions;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final /* synthetic */ class d3 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18010k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f18011l;

    public /* synthetic */ d3(Context context, int i6) {
        this.f18010k = i6;
        this.f18011l = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:63|(1:65)|66|(6:68|(4:73|(1:75)|76|(8:78|79|(1:217)(1:83)|84|(3:215|89|(23:126|127|129|130|131|132|133|(2:136|134)|137|138|139|140|141|(2:145|(19:148|149|150|151|(1:153)|154|155|156|157|(1:171)(1:164)|(1:170)(1:169)|93|94|(5:100|(1:102)|(1:108)|(1:106)|107)|109|(4:111|(1:113)|114|(1:116))|118|119|(3:121|122|123)(1:124)))|205|93|94|(8:96|98|100|(0)|(0)|108|(0)|107)|109|(0)|118|119|(0)(0))(10:91|92|93|94|(0)|109|(0)|118|119|(0)(0)))|88|89|(0)(0)))|219|(1:225)|226|(4:228|(1:230)|231|(1:233))(1:234))|235|92|93|94|(0)|109|(0)|118|119|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:102:0x043a A[Catch: all -> 0x044a, TryCatch #7 {all -> 0x044a, blocks: (B:94:0x0429, B:96:0x042d, B:98:0x0431, B:100:0x0435, B:102:0x043a, B:106:0x045b, B:107:0x045e, B:108:0x0450, B:109:0x0465, B:111:0x0469, B:113:0x046d, B:114:0x0470, B:116:0x0474), top: B:93:0x0429 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x045b A[Catch: all -> 0x044a, TryCatch #7 {all -> 0x044a, blocks: (B:94:0x0429, B:96:0x042d, B:98:0x0431, B:100:0x0435, B:102:0x043a, B:106:0x045b, B:107:0x045e, B:108:0x0450, B:109:0x0465, B:111:0x0469, B:113:0x046d, B:114:0x0470, B:116:0x0474), top: B:93:0x0429 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0469 A[Catch: all -> 0x044a, TryCatch #7 {all -> 0x044a, blocks: (B:94:0x0429, B:96:0x042d, B:98:0x0431, B:100:0x0435, B:102:0x043a, B:106:0x045b, B:107:0x045e, B:108:0x0450, B:109:0x0465, B:111:0x0469, B:113:0x046d, B:114:0x0470, B:116:0x0474), top: B:93:0x0429 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04ab A[Catch: all -> 0x04c8, TryCatch #5 {all -> 0x04c8, blocks: (B:175:0x04a7, B:177:0x04ab, B:179:0x04af, B:181:0x04b3, B:183:0x04b8, B:187:0x04d9, B:188:0x04dc, B:189:0x04ce, B:190:0x04e3, B:192:0x04e7, B:194:0x04eb, B:195:0x04ee, B:197:0x04f2), top: B:174:0x04a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04b8 A[Catch: all -> 0x04c8, TryCatch #5 {all -> 0x04c8, blocks: (B:175:0x04a7, B:177:0x04ab, B:179:0x04af, B:181:0x04b3, B:183:0x04b8, B:187:0x04d9, B:188:0x04dc, B:189:0x04ce, B:190:0x04e3, B:192:0x04e7, B:194:0x04eb, B:195:0x04ee, B:197:0x04f2), top: B:174:0x04a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04d9 A[Catch: all -> 0x04c8, TryCatch #5 {all -> 0x04c8, blocks: (B:175:0x04a7, B:177:0x04ab, B:179:0x04af, B:181:0x04b3, B:183:0x04b8, B:187:0x04d9, B:188:0x04dc, B:189:0x04ce, B:190:0x04e3, B:192:0x04e7, B:194:0x04eb, B:195:0x04ee, B:197:0x04f2), top: B:174:0x04a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04e7 A[Catch: all -> 0x04c8, TryCatch #5 {all -> 0x04c8, blocks: (B:175:0x04a7, B:177:0x04ab, B:179:0x04af, B:181:0x04b3, B:183:0x04b8, B:187:0x04d9, B:188:0x04dc, B:189:0x04ce, B:190:0x04e3, B:192:0x04e7, B:194:0x04eb, B:195:0x04ee, B:197:0x04f2), top: B:174:0x04a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042d A[Catch: all -> 0x044a, TryCatch #7 {all -> 0x044a, blocks: (B:94:0x0429, B:96:0x042d, B:98:0x0431, B:100:0x0435, B:102:0x043a, B:106:0x045b, B:107:0x045e, B:108:0x0450, B:109:0x0465, B:111:0x0469, B:113:0x046d, B:114:0x0470, B:116:0x0474), top: B:93:0x0429 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bundle bundle;
        ActivityOptions makeBasic;
        ActivityOptions pendingIntentCreatorBackgroundActivityStartMode;
        int i6;
        int i7;
        int i8;
        long j6;
        int i9;
        boolean z5;
        boolean z6;
        boolean z7;
        EGLDisplay eGLDisplay;
        boolean z8;
        boolean z9;
        long j7;
        long j8;
        int i10;
        long j9;
        float f6;
        Display display;
        int i11 = 1;
        switch (this.f18010k) {
            case 0:
                Context context = this.f18011l;
                try {
                    Intent addFlags = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME").setPackage(context.getPackageName()).addFlags(268435456);
                    if (Build.VERSION.SDK_INT >= 34) {
                        makeBasic = ActivityOptions.makeBasic();
                        pendingIntentCreatorBackgroundActivityStartMode = makeBasic.setPendingIntentCreatorBackgroundActivityStartMode(1);
                        bundle = pendingIntentCreatorBackgroundActivityStartMode.toBundle();
                    } else {
                        bundle = null;
                    }
                    PendingIntent activity = PendingIntent.getActivity(context, 0, addFlags, 1409286144, bundle);
                    AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
                    if (alarmManager != null) {
                        alarmManager.set(3, SystemClock.elapsedRealtime() + 50, activity);
                    }
                    Process.killProcess(Process.myPid());
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                Context context2 = this.f18011l;
                String str = "";
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused2) {
                }
                EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
                EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                try {
                    try {
                        PowerManager powerManager = (PowerManager) context2.getSystemService("power");
                        if (powerManager != null && powerManager.isPowerSaveMode()) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        eGLDisplay2 = EGL14.eglGetDisplay(0);
                        eGLDisplay = EGL14.EGL_NO_DISPLAY;
                    } catch (Throwable unused3) {
                    }
                    if (eGLDisplay2 == eGLDisplay) {
                        if (eGLDisplay2 != eGLDisplay && eGLContext != EGL14.EGL_NO_CONTEXT && eGLSurface != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                        }
                        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                                EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                            }
                            if (eGLContext == EGL14.EGL_NO_CONTEXT) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        int[] iArr = new int[2];
                        if (!EGL14.eglInitialize(eGLDisplay2, iArr, 0, iArr, 1)) {
                            if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY && eGLContext != EGL14.EGL_NO_CONTEXT && eGLSurface != EGL14.EGL_NO_SURFACE) {
                                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
                            }
                            if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                                    EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                                }
                                if (eGLContext == EGL14.EGL_NO_CONTEXT) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            EGLConfig[] eGLConfigArr = new EGLConfig[1];
                            int[] iArr2 = new int[1];
                            try {
                            } catch (Throwable unused4) {
                                eGLDisplay2 = eGLDisplay2;
                                i6 = 0;
                                i7 = 0;
                                i8 = 0;
                                j6 = -1;
                                i9 = 0;
                                try {
                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY && eGLContext != EGL14.EGL_NO_CONTEXT && eGLSurface != EGL14.EGL_NO_SURFACE) {
                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                        if (i9 != 0) {
                                            GLES20.glBindFramebuffer(36160, 0);
                                            GLES20.glDeleteFramebuffers(1, new int[]{i9}, 0);
                                        }
                                        if (i7 == 0 || i8 != 0) {
                                            GLES20.glDeleteTextures(2, new int[]{i8, i7}, 0);
                                        }
                                        if (i6 != 0) {
                                            GLES20.glDeleteProgram(i6);
                                        }
                                        EGLSurface eGLSurface4 = EGL14.EGL_NO_SURFACE;
                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface4, eGLSurface4, EGL14.EGL_NO_CONTEXT);
                                    }
                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                                            EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                                        }
                                        if (eGLContext != EGL14.EGL_NO_CONTEXT) {
                                            EGL14.eglDestroyContext(eGLDisplay2, eGLContext);
                                        }
                                    }
                                } catch (Throwable unused5) {
                                }
                                z5 = false;
                                z6 = false;
                                long j10 = j6;
                                if (!z5) {
                                }
                            }
                            if (EGL14.eglChooseConfig(eGLDisplay2, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] != 0) {
                                eGLContext = EGL14.eglCreateContext(eGLDisplay2, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
                                if (eGLContext == EGL14.EGL_NO_CONTEXT) {
                                    EGL14.eglGetError();
                                    eGLContext = EGL14.eglCreateContext(eGLDisplay2, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                                }
                                if (eGLContext != EGL14.EGL_NO_CONTEXT) {
                                    eGLSurface = EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfigArr[0], new int[]{12375, 16, 12374, 16, 12344}, 0);
                                    if (eGLSurface != EGL14.EGL_NO_SURFACE && EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext)) {
                                        String glGetString = GLES20.glGetString(7937);
                                        if (glGetString != null) {
                                            str = glGetString;
                                        }
                                        int o5 = f3.o(str);
                                        if (o5 >= 0) {
                                            try {
                                                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                                                j9 = displayMetrics.widthPixels * displayMetrics.heightPixels;
                                                DisplayManager displayManager = (DisplayManager) context2.getSystemService("display");
                                                if (displayManager != null && (display = displayManager.getDisplay(0)) != null) {
                                                    f6 = display.getRefreshRate();
                                                } else {
                                                    f6 = 60.0f;
                                                }
                                            } catch (Throwable unused6) {
                                            }
                                            if (f6 >= 85.0f || j9 >= 3686400) {
                                                j7 = 4500;
                                                i6 = f3.k(m3.n.m(), m3.n.l());
                                                if (i6 == 0) {
                                                    try {
                                                        int[] iArr3 = new int[2];
                                                        GLES20.glGenTextures(2, iArr3, 0);
                                                        i8 = iArr3[0];
                                                        try {
                                                            i7 = iArr3[1];
                                                            try {
                                                                ByteBuffer order = ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder());
                                                                IntBuffer asIntBuffer = order.asIntBuffer();
                                                                j8 = j7;
                                                                for (int i12 = 0; i12 < 16384; i12++) {
                                                                    asIntBuffer.put(-2843558);
                                                                }
                                                                order.position(0);
                                                                GLES20.glBindTexture(3553, i8);
                                                                GLES20.glTexParameteri(3553, 10241, 9729);
                                                                GLES20.glTexParameteri(3553, 10240, 9729);
                                                                GLES20.glTexParameteri(3553, 10242, 33071);
                                                                GLES20.glTexParameteri(3553, 10243, 33071);
                                                                GLES20.glTexImage2D(3553, 0, 6408, 128, 128, 0, 6408, 5121, order);
                                                                GLES20.glBindTexture(3553, i7);
                                                                GLES20.glTexParameteri(3553, 10241, 9729);
                                                                GLES20.glTexParameteri(3553, 10240, 9729);
                                                                GLES20.glTexParameteri(3553, 10242, 33071);
                                                                GLES20.glTexParameteri(3553, 10243, 33071);
                                                                GLES20.glTexImage2D(3553, 0, 6408, 128, 128, 0, 6408, 5121, null);
                                                                int[] iArr4 = new int[1];
                                                                GLES20.glGenFramebuffers(1, iArr4, 0);
                                                                i10 = iArr4[0];
                                                                try {
                                                                    GLES20.glBindFramebuffer(36160, i10);
                                                                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, i7, 0);
                                                                } catch (Throwable unused7) {
                                                                    i9 = i10;
                                                                }
                                                            } catch (Throwable unused8) {
                                                                j6 = -1;
                                                                i9 = 0;
                                                                if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                }
                                                                if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                }
                                                                z5 = false;
                                                                z6 = false;
                                                                long j102 = j6;
                                                                if (!z5) {
                                                                }
                                                            }
                                                        } catch (Throwable unused9) {
                                                            i7 = 0;
                                                        }
                                                    } catch (Throwable unused10) {
                                                        i7 = 0;
                                                        i8 = 0;
                                                        j6 = -1;
                                                        i9 = 0;
                                                        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                        }
                                                        if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                        }
                                                        z5 = false;
                                                        z6 = false;
                                                        long j1022 = j6;
                                                        if (!z5) {
                                                        }
                                                    }
                                                    if (i10 != 0 && GLES20.glCheckFramebufferStatus(36160) == 36053) {
                                                        int glGetAttribLocation = GLES20.glGetAttribLocation(i6, "aPosition");
                                                        int glGetAttribLocation2 = GLES20.glGetAttribLocation(i6, "aCoord");
                                                        if (glGetAttribLocation >= 0 && glGetAttribLocation2 >= 0) {
                                                            FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                                                            asFloatBuffer.put(new float[]{-1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f}).position(0);
                                                            FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
                                                            i9 = i10;
                                                            try {
                                                                asFloatBuffer2.put(new float[]{-128.0f, -128.0f, -128.0f, 128.0f, 128.0f, -128.0f, 128.0f, 128.0f}).position(0);
                                                                GLES20.glViewport(0, 0, 128, 128);
                                                                GLES20.glDisable(2929);
                                                                GLES20.glDisable(2884);
                                                                GLES20.glDisable(3042);
                                                                GLES20.glDisable(3024);
                                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                                                                GLES20.glUseProgram(i6);
                                                                GLES20.glActiveTexture(33984);
                                                                GLES20.glBindTexture(3553, i8);
                                                                GLES20.glUniform1i(GLES20.glGetUniformLocation(i6, "uTexture"), 0);
                                                                GLES20.glUniform2f(GLES20.glGetUniformLocation(i6, "uHalfSize"), 128.0f, 128.0f);
                                                                GLES20.glUniform2f(GLES20.glGetUniformLocation(i6, "uInvScreenSize"), 9.259259E-4f, 4.1666668E-4f);
                                                                GLES20.glUniform2f(GLES20.glGetUniformLocation(i6, "uUvSpan"), 0.23703703f, 0.10666667f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uCornerRadius"), 44.0f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uGradRadius"), 66.0f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uInvRefractionHeight"), 0.04f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uRefractionAmount"), -60.0f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uDepthEffect"), 1.0f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uDispScale"), 5.46f);
                                                                GLES20.glUniform2f(GLES20.glGetUniformLocation(i6, "uHighlightNormal"), 0.7071f, 0.7071f);
                                                                GLES20.glUniform1f(GLES20.glGetUniformLocation(i6, "uHalfStroke"), 1.5f);
                                                                int glGetUniformLocation = GLES20.glGetUniformLocation(i6, "uUvOrigin");
                                                                GLES20.glEnableVertexAttribArray(glGetAttribLocation);
                                                                GLES20.glVertexAttribPointer(glGetAttribLocation, 2, 5126, false, 0, (Buffer) asFloatBuffer);
                                                                GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
                                                                GLES20.glVertexAttribPointer(glGetAttribLocation2, 2, 5126, false, 0, (Buffer) asFloatBuffer2);
                                                                GLES20.glClear(16384);
                                                                GLES20.glUniform2f(glGetUniformLocation, 0.09259259f, 0.083333336f);
                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                GLES20.glFinish();
                                                                GLES20.glGetError();
                                                                long[] jArr = new long[3];
                                                                int i13 = 0;
                                                                for (int i14 = 3; i13 < i14; i14 = 3) {
                                                                    long nanoTime = System.nanoTime();
                                                                    GLES20.glClear(16384);
                                                                    float f7 = i13;
                                                                    GLES20.glUniform2f(glGetUniformLocation, ((16.0f * f7) + 120.0f) * 9.259259E-4f, ((f7 * 8.0f) + 220.0f) * 4.1666668E-4f);
                                                                    GLES20.glDrawArrays(5, 0, 4);
                                                                    GLES20.glFinish();
                                                                    jArr[i13] = (System.nanoTime() - nanoTime) / 1000;
                                                                    i13++;
                                                                    glGetUniformLocation = glGetUniformLocation;
                                                                }
                                                                int glGetError = GLES20.glGetError();
                                                                Arrays.sort(jArr);
                                                                long j11 = jArr[1];
                                                                try {
                                                                    GLES20.glDisableVertexAttribArray(glGetAttribLocation);
                                                                    GLES20.glDisableVertexAttribArray(glGetAttribLocation2);
                                                                    if (glGetError == 0 && (o5 == 1 || (j11 > 0 && j11 <= j8))) {
                                                                        z9 = true;
                                                                    } else {
                                                                        z9 = false;
                                                                    }
                                                                    if (!z9 && (z7 || o5 == 1)) {
                                                                        j6 = j11;
                                                                        z8 = true;
                                                                    } else {
                                                                        j6 = j11;
                                                                        z8 = false;
                                                                    }
                                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY && eGLContext != EGL14.EGL_NO_CONTEXT && eGLSurface != EGL14.EGL_NO_SURFACE) {
                                                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                                                        if (i9 != 0) {
                                                                            GLES20.glBindFramebuffer(36160, 0);
                                                                            GLES20.glDeleteFramebuffers(1, new int[]{i9}, 0);
                                                                        }
                                                                        if (i7 == 0 || i8 != 0) {
                                                                            GLES20.glDeleteTextures(2, new int[]{i8, i7}, 0);
                                                                        }
                                                                        if (i6 != 0) {
                                                                            GLES20.glDeleteProgram(i6);
                                                                        }
                                                                        EGLSurface eGLSurface5 = EGL14.EGL_NO_SURFACE;
                                                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface5, eGLSurface5, EGL14.EGL_NO_CONTEXT);
                                                                    }
                                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                                                                            EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                                                                        }
                                                                        if (eGLContext != EGL14.EGL_NO_CONTEXT) {
                                                                            EGL14.eglDestroyContext(eGLDisplay2, eGLContext);
                                                                        }
                                                                    }
                                                                    z5 = z8;
                                                                    z6 = z9;
                                                                } catch (Throwable unused11) {
                                                                    j6 = j11;
                                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                                                        if (i9 != 0) {
                                                                        }
                                                                        if (i7 == 0) {
                                                                        }
                                                                        GLES20.glDeleteTextures(2, new int[]{i8, i7}, 0);
                                                                        if (i6 != 0) {
                                                                        }
                                                                        EGLSurface eGLSurface42 = EGL14.EGL_NO_SURFACE;
                                                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface42, eGLSurface42, EGL14.EGL_NO_CONTEXT);
                                                                    }
                                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                    }
                                                                    z5 = false;
                                                                    z6 = false;
                                                                    long j10222 = j6;
                                                                    if (!z5) {
                                                                    }
                                                                }
                                                            } catch (Throwable unused12) {
                                                                j6 = -1;
                                                                if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                }
                                                                if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                                }
                                                                z5 = false;
                                                                z6 = false;
                                                                long j102222 = j6;
                                                                if (!z5) {
                                                                }
                                                            }
                                                            long j1022222 = j6;
                                                            if (!z5) {
                                                                f3.f18263p = Boolean.valueOf(z6);
                                                                context2.getSharedPreferences("liquid_glass_hw_probe", 0).edit().putInt("probe_version", 3).putString("probe_fingerprint", Build.FINGERPRINT).putBoolean("probe_completed", true).putBoolean("probe_supported", z6).putString("probe_gpu_renderer", str).putLong("probe_avg_frame_us", j1022222).commit();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    i9 = i10;
                                                    z8 = false;
                                                    z9 = false;
                                                    j6 = -1;
                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                                        if (i9 != 0) {
                                                        }
                                                        if (i7 == 0) {
                                                        }
                                                        GLES20.glDeleteTextures(2, new int[]{i8, i7}, 0);
                                                        if (i6 != 0) {
                                                        }
                                                        EGLSurface eGLSurface52 = EGL14.EGL_NO_SURFACE;
                                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface52, eGLSurface52, EGL14.EGL_NO_CONTEXT);
                                                    }
                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                    long j10222222 = j6;
                                                    if (!z5) {
                                                    }
                                                } else {
                                                    z8 = false;
                                                    z9 = false;
                                                    i7 = 0;
                                                    i8 = 0;
                                                    j6 = -1;
                                                    i9 = 0;
                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                    }
                                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                                    }
                                                    z5 = z8;
                                                    z6 = z9;
                                                    long j102222222 = j6;
                                                    if (!z5) {
                                                    }
                                                }
                                            }
                                            j7 = 6000;
                                            i6 = f3.k(m3.n.m(), m3.n.l());
                                            if (i6 == 0) {
                                            }
                                        }
                                    }
                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY && eGLContext != EGL14.EGL_NO_CONTEXT && eGLSurface != EGL14.EGL_NO_SURFACE) {
                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                        EGLSurface eGLSurface6 = EGL14.EGL_NO_SURFACE;
                                        EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface6, eGLSurface6, EGL14.EGL_NO_CONTEXT);
                                    }
                                    if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                        if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                                            EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                                        }
                                        if (eGLContext == EGL14.EGL_NO_CONTEXT) {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                z8 = false;
                                z9 = false;
                                i6 = 0;
                                i7 = 0;
                                i8 = 0;
                                j6 = -1;
                                i9 = 0;
                                if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                }
                                if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                }
                                z5 = z8;
                                z6 = z9;
                                long j1022222222 = j6;
                                if (!z5) {
                                }
                            }
                            if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY && eGLContext != EGL14.EGL_NO_CONTEXT && eGLSurface != EGL14.EGL_NO_SURFACE) {
                                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, eGLContext);
                                EGLSurface eGLSurface7 = EGL14.EGL_NO_SURFACE;
                                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface7, eGLSurface7, EGL14.EGL_NO_CONTEXT);
                            }
                            if (eGLDisplay2 != EGL14.EGL_NO_DISPLAY) {
                                if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                                    EGL14.eglDestroySurface(eGLDisplay2, eGLSurface);
                                }
                                if (eGLContext == EGL14.EGL_NO_CONTEXT) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    }
                    EGL14.eglDestroyContext(eGLDisplay2, eGLContext);
                    return;
                } catch (Throwable unused13) {
                    return;
                }
            default:
                Thread thread = new Thread(new d3(this.f18011l, i11), "LG-GpuProbe");
                thread.setPriority(1);
                thread.start();
                return;
        }
    }
}
