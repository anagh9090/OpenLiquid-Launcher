package com.bumptech.glide;

import B1.N;
import B1.V0;
import B3.w;
import D.v;
import D.x;
import I3.q;
import I3.r;
import P4.AbstractC0108p;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.C0584e;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.Iq;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1648s1;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import com.luutinhit.launcherios.customui.SmoothRatingBar;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.zip.ZipException;
import k0.AbstractC1854a;
import m.P;
import y4.C2258d;
import y4.InterfaceC2257c;
import y4.InterfaceC2259e;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f6762a = true;

    public static int A(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 == 2) {
            return 3;
        }
        if (i6 == 3) {
            return 4;
        }
        if (i6 == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i6 == 5) {
            return 6;
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "Could not convert ", " to NetworkType"));
    }

    public static int B(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    public static int C(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 == 2) {
            return 3;
        }
        if (i6 == 3) {
            return 4;
        }
        if (i6 == 4) {
            return 5;
        }
        if (i6 == 5) {
            return 6;
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "Could not convert ", " to State"));
    }

    public static InterfaceC2257c D(InterfaceC2257c interfaceC2257c) {
        A4.c cVar;
        InterfaceC2257c interfaceC2257c2;
        I4.d.e(interfaceC2257c, "<this>");
        if (interfaceC2257c instanceof A4.c) {
            cVar = (A4.c) interfaceC2257c;
        } else {
            cVar = null;
        }
        if (cVar != null && (interfaceC2257c = cVar.f167m) == null) {
            y4.h hVar = cVar.f166l;
            I4.d.b(hVar);
            InterfaceC2259e interfaceC2259e = (InterfaceC2259e) hVar.j(C2258d.f25138k);
            if (interfaceC2259e != null) {
                interfaceC2257c2 = new R4.f((AbstractC0108p) interfaceC2259e, cVar);
            } else {
                interfaceC2257c2 = cVar;
            }
            cVar.f167m = interfaceC2257c2;
            return interfaceC2257c2;
        }
        return interfaceC2257c;
    }

    public static boolean E(Context context) {
        Activity activity;
        if (context != null) {
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity != null) {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean F(Context context) {
        Activity activity;
        boolean z5;
        Context context2 = context;
        while (true) {
            if (context2 instanceof ContextWrapper) {
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            } else {
                activity = null;
                break;
            }
        }
        if (activity instanceof Launcher) {
            return ((Launcher) activity).isDarkMode;
        }
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            z5 = true;
        } else {
            z5 = false;
        }
        try {
            SharedPreferences x2 = e5.b.x(context);
            if (x2.contains("dark_mode")) {
                return x2.getBoolean("dark_mode", z5);
            }
        } catch (Throwable unused) {
        }
        return z5;
    }

    public static boolean G(Uri uri) {
        if (uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }

    public static int I(Bitmap bitmap) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        i("glGenTextures");
        int i6 = iArr[0];
        if (i6 != 0) {
            GLES20.glBindTexture(3553, i6);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            i("texImage2D");
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0 && (width & (width - 1)) == 0 && (height & (height - 1)) == 0) {
                GLES20.glGenerateMipmap(3553);
                GLES20.glTexParameteri(3553, 10241, 9987);
            } else {
                GLES20.glTexParameteri(3553, 10241, 9729);
            }
            GLES20.glTexParameteri(3553, 10240, 9729);
        }
        int i7 = iArr[0];
        if (i7 != 0) {
            return i7;
        }
        throw new RuntimeException("Error loading texture (empty texture handle).");
    }

    public static void J(Context context) {
        try {
            e5.b.x(context).edit().putBoolean("not_show_exit_dialog", true).apply();
            Intent intent = new Intent("com.luutinhit.launcher.ACTION_RATING_STATUS_UPDATED");
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void K(H.d[] dVarArr, Path path) {
        int i6;
        int i7;
        H.d dVar;
        int i8;
        char c6;
        boolean z5;
        boolean z6;
        float f6;
        float f7;
        float f8;
        float f9;
        H.d dVar2;
        boolean z7;
        boolean z8;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        Path path2 = path;
        float[] fArr = new float[6];
        int length = dVarArr.length;
        char c7 = 'm';
        char c8 = 0;
        char c9 = 'm';
        int i9 = 0;
        while (i9 < length) {
            H.d dVar3 = dVarArr[i9];
            char c10 = dVar3.f1416a;
            float f18 = fArr[c8];
            float f19 = fArr[1];
            float f20 = fArr[2];
            float f21 = fArr[3];
            float f22 = fArr[4];
            float f23 = fArr[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i6 = 7;
                    break;
                case 'C':
                case 'c':
                    i6 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i6 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i6 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f22, f23);
                    f18 = f22;
                    f20 = f18;
                    f19 = f23;
                    f21 = f19;
                    break;
            }
            i6 = 2;
            float f24 = f19;
            float f25 = f22;
            float f26 = f23;
            float f27 = f18;
            int i10 = 0;
            while (true) {
                float[] fArr2 = dVar3.f1417b;
                if (i10 < fArr2.length) {
                    if (c10 != 'A') {
                        if (c10 != 'C') {
                            if (c10 != 'H') {
                                if (c10 != 'Q') {
                                    if (c10 != 'V') {
                                        if (c10 != 'a') {
                                            if (c10 != 'c') {
                                                if (c10 != 'h') {
                                                    if (c10 != 'q') {
                                                        if (c10 != 'v') {
                                                            if (c10 != 'L') {
                                                                if (c10 != 'M') {
                                                                    if (c10 != 'S') {
                                                                        if (c10 != 'T') {
                                                                            if (c10 != 'l') {
                                                                                if (c10 != c7) {
                                                                                    if (c10 != 's') {
                                                                                        if (c10 != 't') {
                                                                                            i7 = i10;
                                                                                        } else {
                                                                                            if (c9 != 'q' && c9 != 't' && c9 != 'Q' && c9 != 'T') {
                                                                                                f17 = 0.0f;
                                                                                                f16 = 0.0f;
                                                                                            } else {
                                                                                                f16 = f27 - f20;
                                                                                                f17 = f24 - f21;
                                                                                            }
                                                                                            int i11 = i10 + 1;
                                                                                            path2.rQuadTo(f16, f17, fArr2[i10], fArr2[i11]);
                                                                                            float f28 = f16 + f27;
                                                                                            float f29 = f24 + f17;
                                                                                            float f30 = f27 + fArr2[i10];
                                                                                            f24 += fArr2[i11];
                                                                                            f21 = f29;
                                                                                            i7 = i10;
                                                                                            dVar = dVar3;
                                                                                            f7 = f30;
                                                                                            f20 = f28;
                                                                                            f6 = f24;
                                                                                            i8 = i9;
                                                                                            c6 = c10;
                                                                                        }
                                                                                    } else {
                                                                                        if (c9 != 'c' && c9 != 's' && c9 != 'C' && c9 != 'S') {
                                                                                            f15 = 0.0f;
                                                                                            f14 = 0.0f;
                                                                                        } else {
                                                                                            f14 = f24 - f21;
                                                                                            f15 = f27 - f20;
                                                                                        }
                                                                                        int i12 = i10 + 1;
                                                                                        int i13 = i10 + 2;
                                                                                        int i14 = i10 + 3;
                                                                                        i7 = i10;
                                                                                        path2.rCubicTo(f15, f14, fArr2[i10], fArr2[i12], fArr2[i13], fArr2[i14]);
                                                                                        f10 = fArr2[i7] + f27;
                                                                                        f11 = f24 + fArr2[i12];
                                                                                        f27 += fArr2[i13];
                                                                                        f12 = fArr2[i14];
                                                                                    }
                                                                                } else {
                                                                                    i7 = i10;
                                                                                    float f31 = fArr2[i7];
                                                                                    f27 += f31;
                                                                                    float f32 = fArr2[i7 + 1];
                                                                                    f24 += f32;
                                                                                    if (i7 > 0) {
                                                                                        path2.rLineTo(f31, f32);
                                                                                    } else {
                                                                                        path2.rMoveTo(f31, f32);
                                                                                        dVar = dVar3;
                                                                                        f7 = f27;
                                                                                        f25 = f7;
                                                                                        f6 = f24;
                                                                                        f26 = f6;
                                                                                        i8 = i9;
                                                                                        c6 = c10;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                i7 = i10;
                                                                                int i15 = i7 + 1;
                                                                                path2.rLineTo(fArr2[i7], fArr2[i15]);
                                                                                f27 += fArr2[i7];
                                                                                f13 = fArr2[i15];
                                                                            }
                                                                        } else {
                                                                            i7 = i10;
                                                                            if (c9 == 'q' || c9 == 't' || c9 == 'Q' || c9 == 'T') {
                                                                                f27 = (f27 * 2.0f) - f20;
                                                                                f24 = (f24 * 2.0f) - f21;
                                                                            }
                                                                            float f33 = f24;
                                                                            float f34 = fArr2[i7];
                                                                            int i16 = i7 + 1;
                                                                            path2.quadTo(f27, f33, f34, fArr2[i16]);
                                                                            f21 = f33;
                                                                            f7 = fArr2[i7];
                                                                            f6 = fArr2[i16];
                                                                            i8 = i9;
                                                                            dVar = dVar3;
                                                                            f20 = f27;
                                                                            c6 = c10;
                                                                        }
                                                                    } else {
                                                                        i7 = i10;
                                                                        if (c9 == 'c' || c9 == 's' || c9 == 'C' || c9 == 'S') {
                                                                            f27 = (f27 * 2.0f) - f20;
                                                                            f24 = (f24 * 2.0f) - f21;
                                                                        }
                                                                        float f35 = f27;
                                                                        float f36 = f24;
                                                                        int i17 = i7 + 1;
                                                                        int i18 = i7 + 2;
                                                                        int i19 = i7 + 3;
                                                                        path2.cubicTo(f35, f36, fArr2[i7], fArr2[i17], fArr2[i18], fArr2[i19]);
                                                                        f8 = fArr2[i7];
                                                                        float f37 = fArr2[i17];
                                                                        f9 = fArr2[i18];
                                                                        f21 = f37;
                                                                        f6 = fArr2[i19];
                                                                        i8 = i9;
                                                                        dVar = dVar3;
                                                                        c6 = c10;
                                                                    }
                                                                } else {
                                                                    i7 = i10;
                                                                    f7 = fArr2[i7];
                                                                    f6 = fArr2[i7 + 1];
                                                                    if (i7 > 0) {
                                                                        path2.lineTo(f7, f6);
                                                                    } else {
                                                                        path2.moveTo(f7, f6);
                                                                        f25 = f7;
                                                                        f26 = f6;
                                                                    }
                                                                }
                                                            } else {
                                                                i7 = i10;
                                                                int i20 = i7 + 1;
                                                                path2.lineTo(fArr2[i7], fArr2[i20]);
                                                                f7 = fArr2[i7];
                                                                f6 = fArr2[i20];
                                                            }
                                                            i8 = i9;
                                                            dVar = dVar3;
                                                            c6 = c10;
                                                        } else {
                                                            i7 = i10;
                                                            path2.rLineTo(0.0f, fArr2[i7]);
                                                            f13 = fArr2[i7];
                                                        }
                                                        f24 += f13;
                                                    } else {
                                                        i7 = i10;
                                                        int i21 = i7 + 1;
                                                        int i22 = i7 + 2;
                                                        int i23 = i7 + 3;
                                                        path2.rQuadTo(fArr2[i7], fArr2[i21], fArr2[i22], fArr2[i23]);
                                                        f10 = fArr2[i7] + f27;
                                                        f11 = f24 + fArr2[i21];
                                                        f27 += fArr2[i22];
                                                        f12 = fArr2[i23];
                                                    }
                                                    f24 += f12;
                                                    f20 = f10;
                                                    f21 = f11;
                                                } else {
                                                    i7 = i10;
                                                    path2.rLineTo(fArr2[i7], 0.0f);
                                                    f27 += fArr2[i7];
                                                }
                                            } else {
                                                i7 = i10;
                                                int i24 = i7 + 2;
                                                int i25 = i7 + 3;
                                                int i26 = i7 + 4;
                                                int i27 = i7 + 5;
                                                path2.rCubicTo(fArr2[i7], fArr2[i7 + 1], fArr2[i24], fArr2[i25], fArr2[i26], fArr2[i27]);
                                                float f38 = fArr2[i24] + f27;
                                                float f39 = f24 + fArr2[i25];
                                                f27 += fArr2[i26];
                                                f24 += fArr2[i27];
                                                f20 = f38;
                                                f21 = f39;
                                            }
                                            dVar = dVar3;
                                            f7 = f27;
                                            f6 = f24;
                                            i8 = i9;
                                            c6 = c10;
                                        } else {
                                            i7 = i10;
                                            int i28 = i7 + 5;
                                            float f40 = fArr2[i28] + f27;
                                            int i29 = i7 + 6;
                                            float f41 = fArr2[i29] + f24;
                                            float f42 = fArr2[i7];
                                            float f43 = fArr2[i7 + 1];
                                            float f44 = fArr2[i7 + 2];
                                            if (fArr2[i7 + 3] != 0.0f) {
                                                dVar2 = dVar3;
                                                z7 = true;
                                            } else {
                                                dVar2 = dVar3;
                                                z7 = false;
                                            }
                                            dVar = dVar2;
                                            float f45 = f27;
                                            c6 = c10;
                                            if (fArr2[i7 + 4] != 0.0f) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            float f46 = f24;
                                            i8 = i9;
                                            H.d.a(path, f45, f46, f40, f41, f42, f43, f44, z7, z8);
                                            f7 = f45 + fArr2[i28];
                                            f6 = f46 + fArr2[i29];
                                            f20 = f7;
                                            f21 = f6;
                                        }
                                    } else {
                                        i7 = i10;
                                        i8 = i9;
                                        dVar = dVar3;
                                        f7 = f27;
                                        c6 = c10;
                                        path2.lineTo(f7, fArr2[i7]);
                                        f6 = fArr2[i7];
                                    }
                                } else {
                                    i7 = i10;
                                    i8 = i9;
                                    dVar = dVar3;
                                    c6 = c10;
                                    int i30 = i7 + 1;
                                    int i31 = i7 + 2;
                                    int i32 = i7 + 3;
                                    path2.quadTo(fArr2[i7], fArr2[i30], fArr2[i31], fArr2[i32]);
                                    f8 = fArr2[i7];
                                    float f47 = fArr2[i30];
                                    f9 = fArr2[i31];
                                    f21 = f47;
                                    f6 = fArr2[i32];
                                }
                                f20 = f8;
                                f7 = f9;
                            } else {
                                i7 = i10;
                                dVar = dVar3;
                                c6 = c10;
                                f6 = f24;
                                i8 = i9;
                                path2.lineTo(fArr2[i7], f6);
                                f7 = fArr2[i7];
                            }
                        } else {
                            i7 = i10;
                            i8 = i9;
                            dVar = dVar3;
                            c6 = c10;
                            int i33 = i7 + 2;
                            int i34 = i7 + 3;
                            int i35 = i7 + 4;
                            int i36 = i7 + 5;
                            path2.cubicTo(fArr2[i7], fArr2[i7 + 1], fArr2[i33], fArr2[i34], fArr2[i35], fArr2[i36]);
                            float f48 = fArr2[i35];
                            float f49 = fArr2[i36];
                            f20 = fArr2[i33];
                            f21 = fArr2[i34];
                            f6 = f49;
                            f7 = f48;
                        }
                    } else {
                        i7 = i10;
                        dVar = dVar3;
                        float f50 = f27;
                        float f51 = f24;
                        i8 = i9;
                        c6 = c10;
                        int i37 = i7 + 5;
                        float f52 = fArr2[i37];
                        int i38 = i7 + 6;
                        float f53 = fArr2[i38];
                        float f54 = fArr2[i7];
                        float f55 = fArr2[i7 + 1];
                        float f56 = fArr2[i7 + 2];
                        if (fArr2[i7 + 3] != 0.0f) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (fArr2[i7 + 4] != 0.0f) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        H.d.a(path, f50, f51, f52, f53, f54, f55, f56, z5, z6);
                        f20 = fArr2[i37];
                        f6 = fArr2[i38];
                        f21 = f6;
                        f7 = f20;
                    }
                    c10 = c6;
                    dVar3 = dVar;
                    i9 = i8;
                    c7 = 'm';
                    f27 = f7;
                    f24 = f6;
                    c9 = c10;
                    i10 = i7 + i6;
                    path2 = path;
                }
            }
            fArr[0] = f27;
            fArr[1] = f24;
            fArr[2] = f20;
            fArr[3] = f21;
            fArr[4] = f25;
            fArr[5] = f26;
            c9 = dVar3.f1416a;
            i9++;
            path2 = path;
            c7 = 'm';
            c8 = 0;
        }
    }

    public static void L(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Animator animator = (Animator) arrayList.get(i6);
            j6 = Math.max(j6, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j6);
        arrayList.add(0, ofInt);
        animatorSet.playTogether(arrayList);
    }

    public static void M(Dialog dialog) {
        Window window;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            Context context = dialog.getContext();
            TypedValue typedValue = new TypedValue();
            context.getResources().getValue(R.dimen.smooth_dialog_dim_amount, typedValue, true);
            window.setDimAmount(typedValue.getFloat());
            window.setGravity(17);
        }
    }

    public static void N(Dialog dialog) {
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static Bitmap O(Bitmap bitmap, int i6, int i7, float f6) {
        return V(Bitmap.createScaledBitmap(bitmap, i6, i7, true), (int) f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void P(TextView textView, ColorStateList colorStateList) {
        textView.getClass();
        if (Build.VERSION.SDK_INT >= 24) {
            D.c.m(textView, colorStateList);
        } else if (textView instanceof R.l) {
            ((R.l) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    public static void Q(TextView textView, int i6) {
        int i7;
        h(i6);
        if (Build.VERSION.SDK_INT >= 28) {
            x.n(textView, i6);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i7 = fontMetricsInt.top;
        } else {
            i7 = fontMetricsInt.ascent;
        }
        if (i6 > Math.abs(i7)) {
            textView.setPadding(textView.getPaddingLeft(), i6 + i7, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void R(TextView textView, int i6) {
        int i7;
        h(i6);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        if (textView.getIncludeFontPadding()) {
            i7 = fontMetricsInt.bottom;
        } else {
            i7 = fontMetricsInt.descent;
        }
        if (i6 > Math.abs(i7)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i6 - i7);
        }
    }

    public static void S(TextView textView, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i6);
        } else {
            textView.setTextAppearance(textView.getContext(), i6);
        }
    }

    public static androidx.appcompat.app.h T(Context context, int i6, int i7, int i8, int i9, boolean z5, Runnable runnable, RunnableC1648s1 runnableC1648s1) {
        String str;
        int i10;
        if (i7 != 0) {
            str = context.getString(i7);
        } else {
            str = null;
        }
        if (E(context)) {
            return null;
        }
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_smooth_confirm, (ViewGroup) null);
        boolean F4 = F(context);
        a0((LinearLayoutRound) inflate.findViewById(R.id.dialog_root), F4);
        TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
        f0(textView, F4);
        textView.setText(i6);
        TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_message);
        c0(textView2, F4);
        if (!TextUtils.isEmpty(str)) {
            textView2.setText(str);
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
        X(smoothButton, F4);
        if (i8 != 0) {
            smoothButton.setText(i8);
        }
        SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.btn_confirm);
        if (z5) {
            if (smoothButton2 != null) {
                Context context2 = smoothButton2.getContext();
                if (F4) {
                    i10 = R.color.smooth_dialog_destructive_dark;
                } else {
                    i10 = R.color.smooth_dialog_destructive_light;
                }
                smoothButton2.setButtonBackgroundColor(android.support.v4.media.session.i.l(context2, i10));
                smoothButton2.setTextColor(android.support.v4.media.session.i.l(context2, R.color.white));
            }
        } else {
            d0(smoothButton2, F4);
        }
        if (i9 != 0) {
            smoothButton2.setText(i9);
        }
        E1.h hVar = new E1.h(context);
        androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
        dVar.f4885k = inflate;
        dVar.f4881f = true;
        androidx.appcompat.app.h f6 = hVar.f();
        M(f6);
        smoothButton.setOnClickListener(new w(4, f6, runnableC1648s1));
        smoothButton2.setOnClickListener(new w(5, f6, runnable));
        f6.show();
        b(f6, context, false);
        return f6;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0127 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:10:0x0095, B:13:0x0105, B:15:0x0127, B:17:0x0135, B:19:0x0140, B:21:0x0159, B:23:0x0164, B:24:0x016d, B:26:0x0174), top: B:9:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0135 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:10:0x0095, B:13:0x0105, B:15:0x0127, B:17:0x0135, B:19:0x0140, B:21:0x0159, B:23:0x0164, B:24:0x016d, B:26:0x0174), top: B:9:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0140 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:10:0x0095, B:13:0x0105, B:15:0x0127, B:17:0x0135, B:19:0x0140, B:21:0x0159, B:23:0x0164, B:24:0x016d, B:26:0x0174), top: B:9:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0159 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:10:0x0095, B:13:0x0105, B:15:0x0127, B:17:0x0135, B:19:0x0140, B:21:0x0159, B:23:0x0164, B:24:0x016d, B:26:0x0174), top: B:9:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0164 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:10:0x0095, B:13:0x0105, B:15:0x0127, B:17:0x0135, B:19:0x0140, B:21:0x0159, B:23:0x0164, B:24:0x016d, B:26:0x0174), top: B:9:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0174 A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #0 {all -> 0x0131, blocks: (B:10:0x0095, B:13:0x0105, B:15:0x0127, B:17:0x0135, B:19:0x0140, B:21:0x0159, B:23:0x0164, B:24:0x016d, B:26:0x0174), top: B:9:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static androidx.appcompat.app.h U(Context context, Runnable runnable) {
        androidx.appcompat.app.h hVar;
        TextView textView;
        int i6;
        final androidx.appcompat.app.h hVar2;
        SmoothButton smoothButton;
        SmoothButton smoothButton2;
        if (E(context)) {
            return null;
        }
        try {
            final Context applicationContext = context.getApplicationContext();
            View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_rating, (ViewGroup) null);
            LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
            final LinearLayoutRound linearLayoutRound2 = (LinearLayoutRound) inflate.findViewById(R.id.feedback_input_container);
            final TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_rating_title);
            final TextView textView3 = (TextView) inflate.findViewById(R.id.dialog_rating_app_name);
            TextView textView4 = (TextView) inflate.findViewById(R.id.dialog_rating_feedback_title);
            final SmoothRatingBar smoothRatingBar = (SmoothRatingBar) inflate.findViewById(R.id.dialog_rating_rating_bar);
            final ImageView imageView = (ImageView) inflate.findViewById(R.id.dialog_rating_icon);
            final AppCompatEditText appCompatEditText = (AppCompatEditText) inflate.findViewById(R.id.dialog_rating_feedback);
            final LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.dialog_rating_buttons);
            final LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.dialog_rating_feedback_buttons);
            SmoothButton smoothButton3 = (SmoothButton) inflate.findViewById(R.id.dialog_rating_button_never);
            SmoothButton smoothButton4 = (SmoothButton) inflate.findViewById(R.id.dialog_rating_button_negative);
            hVar = null;
            try {
                SmoothButton smoothButton5 = (SmoothButton) inflate.findViewById(R.id.dialog_rating_button_positive);
                SmoothButton smoothButton6 = (SmoothButton) inflate.findViewById(R.id.dialog_rating_button_feedback_submit);
                SmoothButton smoothButton7 = (SmoothButton) inflate.findViewById(R.id.dialog_rating_button_feedback_cancel);
                boolean F4 = F(context);
                a0(linearLayoutRound, F4);
                f0(textView3, F4);
                c0(textView2, F4);
                f0(textView4, F4);
                b0(linearLayoutRound2, appCompatEditText, F4);
                X(smoothButton4, F4);
                X(smoothButton3, F4);
                d0(smoothButton5, F4);
                X(smoothButton7, F4);
                d0(smoothButton6, F4);
                if (smoothRatingBar != null) {
                    try {
                        Context applicationContext2 = smoothRatingBar.getContext().getApplicationContext();
                        textView = textView4;
                        try {
                            int l2 = android.support.v4.media.session.i.l(applicationContext2, R.color.yellow);
                            if (F4) {
                                i6 = R.color.smooth_dialog_input_bg_dark;
                            } else {
                                i6 = R.color.grey_200;
                            }
                            int l5 = android.support.v4.media.session.i.l(applicationContext2, i6);
                            smoothRatingBar.f20257k.setColor(l2);
                            smoothRatingBar.f20258l.setColor(l5);
                            smoothRatingBar.invalidate();
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                    }
                    E1.h hVar3 = new E1.h(context);
                    androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar3.f1071l;
                    dVar.f4885k = inflate;
                    dVar.f4881f = false;
                    androidx.appcompat.app.h f6 = hVar3.f();
                    M(f6);
                    f6.setOnDismissListener(new I3.o(appCompatEditText, runnable, 0));
                    if (smoothButton3 != null) {
                        smoothButton3.setOnClickListener(new w(6, applicationContext, f6));
                    }
                    if (smoothButton4 != null) {
                        smoothButton4.setOnClickListener(new I3.k(f6, 2));
                    }
                    if (smoothButton5 == null) {
                        hVar2 = f6;
                        smoothButton = smoothButton6;
                        smoothButton2 = smoothButton7;
                        final TextView textView5 = textView;
                        smoothButton5.setOnClickListener(new View.OnClickListener() { // from class: I3.p
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                Context context2 = applicationContext;
                                com.bumptech.glide.d.J(context2);
                                SmoothRatingBar smoothRatingBar2 = smoothRatingBar;
                                if (smoothRatingBar2 != null && smoothRatingBar2.getRating() >= 5.0f) {
                                    String packageName = context2.getPackageName();
                                    try {
                                        try {
                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
                                            intent.addFlags(268435456);
                                            context2.startActivity(intent);
                                        } catch (Throwable unused3) {
                                            try {
                                                Toast.makeText(context2, R.string.application_not_found, 0).show();
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                    } catch (Throwable unused5) {
                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName));
                                        intent2.addFlags(268435456);
                                        context2.startActivity(intent2);
                                    }
                                    com.bumptech.glide.d.N(hVar2);
                                    return;
                                }
                                TextView textView6 = textView5;
                                if (textView6 != null) {
                                    textView6.setVisibility(0);
                                }
                                LinearLayoutRound linearLayoutRound3 = linearLayoutRound2;
                                if (linearLayoutRound3 != null) {
                                    linearLayoutRound3.setVisibility(0);
                                }
                                AppCompatEditText appCompatEditText2 = appCompatEditText;
                                if (appCompatEditText2 != null) {
                                    appCompatEditText2.setVisibility(0);
                                }
                                LinearLayout linearLayout3 = linearLayout2;
                                if (linearLayout3 != null) {
                                    linearLayout3.setVisibility(0);
                                }
                                LinearLayout linearLayout4 = linearLayout;
                                if (linearLayout4 != null) {
                                    linearLayout4.setVisibility(8);
                                }
                                ImageView imageView2 = imageView;
                                if (imageView2 != null) {
                                    imageView2.setVisibility(8);
                                }
                                TextView textView7 = textView2;
                                if (textView7 != null) {
                                    textView7.setVisibility(8);
                                }
                                TextView textView8 = textView3;
                                if (textView8 != null) {
                                    textView8.setVisibility(8);
                                }
                                if (smoothRatingBar2 != null) {
                                    smoothRatingBar2.setVisibility(8);
                                }
                                if (appCompatEditText2 != null) {
                                    appCompatEditText2.postDelayed(new m(0, appCompatEditText2), 80L);
                                }
                            }
                        });
                    } else {
                        hVar2 = f6;
                        smoothButton = smoothButton6;
                        smoothButton2 = smoothButton7;
                    }
                    if (smoothButton != null) {
                        smoothButton.setOnClickListener(new q(appCompatEditText, applicationContext, hVar2, 0));
                    }
                    if (smoothButton2 != null) {
                        smoothButton2.setOnClickListener(new w(1, appCompatEditText, hVar2));
                    }
                    if (!E(context)) {
                        return null;
                    }
                    hVar2.show();
                    b(hVar2, context, false);
                    return hVar2;
                }
                textView = textView4;
                E1.h hVar32 = new E1.h(context);
                androidx.appcompat.app.d dVar2 = (androidx.appcompat.app.d) hVar32.f1071l;
                dVar2.f4885k = inflate;
                dVar2.f4881f = false;
                androidx.appcompat.app.h f62 = hVar32.f();
                M(f62);
                f62.setOnDismissListener(new I3.o(appCompatEditText, runnable, 0));
                if (smoothButton3 != null) {
                }
                if (smoothButton4 != null) {
                }
                if (smoothButton5 == null) {
                }
                if (smoothButton != null) {
                }
                if (smoothButton2 != null) {
                }
                if (!E(context)) {
                }
            } catch (Throwable th) {
                th = th;
                th.getMessage();
                return hVar;
            }
        } catch (Throwable th2) {
            th = th2;
            hVar = null;
        }
    }

    public static Bitmap V(Bitmap bitmap, int i6) {
        int i7;
        int i8 = i6;
        if (i8 < 1) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i9 = width * height;
        int[] iArr = new int[i9];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = iArr;
        int i10 = width - 1;
        int i11 = height - 1;
        int i12 = i8 + i8;
        int i13 = i12 + 1;
        int[] iArr3 = new int[i9];
        int[] iArr4 = new int[i9];
        int[] iArr5 = new int[i9];
        int[] iArr6 = new int[Math.max(width, height)];
        int i14 = (i12 + 2) >> 1;
        int i15 = i14 * i14;
        int i16 = i15 * 256;
        int[] iArr7 = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr7[i17] = i17 / i15;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i13, 3);
        int i18 = i8 + 1;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i19 < height) {
            int i22 = -i8;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = 0;
            while (i22 <= i8) {
                int[][] iArr9 = iArr8;
                int[] iArr10 = iArr2;
                int i32 = iArr10[Math.min(i10, Math.max(i22, 0)) + i20];
                int[] iArr11 = iArr9[i22 + i8];
                iArr11[0] = (i32 & 16711680) >> 16;
                iArr11[1] = (i32 & 65280) >> 8;
                iArr11[2] = i32 & 255;
                int abs = i18 - Math.abs(i22);
                int i33 = iArr11[0];
                i23 = (i33 * abs) + i23;
                int i34 = iArr11[1];
                i24 = (i34 * abs) + i24;
                int i35 = iArr11[2];
                i25 = (abs * i35) + i25;
                if (i22 > 0) {
                    i29 += i33;
                    i30 += i34;
                    i31 += i35;
                } else {
                    i26 += i33;
                    i27 += i34;
                    i28 += i35;
                }
                i22++;
                iArr8 = iArr9;
                iArr2 = iArr10;
            }
            int[][] iArr12 = iArr8;
            int[] iArr13 = iArr2;
            int i36 = i8;
            int i37 = 0;
            while (i37 < width) {
                iArr3[i20] = iArr7[i23];
                iArr4[i20] = iArr7[i24];
                iArr5[i20] = iArr7[i25];
                int i38 = i23 - i26;
                int i39 = i24 - i27;
                int i40 = i25 - i28;
                int[] iArr14 = iArr12[((i36 - i8) + i13) % i13];
                int i41 = i26 - iArr14[0];
                int i42 = i27 - iArr14[1];
                int i43 = i28 - iArr14[2];
                if (i19 == 0) {
                    i7 = i37;
                    iArr6[i7] = Math.min(i37 + i8 + 1, i10);
                } else {
                    i7 = i37;
                }
                int i44 = iArr13[i21 + iArr6[i7]];
                int i45 = (i44 & 16711680) >> 16;
                iArr14[0] = i45;
                int i46 = (i44 & 65280) >> 8;
                iArr14[1] = i46;
                int i47 = i44 & 255;
                iArr14[2] = i47;
                int i48 = i29 + i45;
                int i49 = i30 + i46;
                int i50 = i31 + i47;
                i23 = i38 + i48;
                i24 = i39 + i49;
                i25 = i40 + i50;
                i36 = (i36 + 1) % i13;
                int[] iArr15 = iArr12[i36 % i13];
                int i51 = iArr15[0];
                i26 = i41 + i51;
                int i52 = iArr15[1];
                i27 = i42 + i52;
                int i53 = iArr15[2];
                i28 = i43 + i53;
                i29 = i48 - i51;
                i30 = i49 - i52;
                i31 = i50 - i53;
                i20++;
                i37 = i7 + 1;
            }
            i21 += width;
            i19++;
            iArr8 = iArr12;
            iArr2 = iArr13;
        }
        int[][] iArr16 = iArr8;
        int[] iArr17 = iArr2;
        int i54 = 0;
        while (i54 < width) {
            int i55 = -i8;
            int i56 = i55 * width;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = 0;
            int i64 = 0;
            int i65 = 0;
            while (i55 <= i8) {
                int max = Math.max(0, i56) + i54;
                int[] iArr18 = iArr16[i55 + i6];
                iArr18[0] = iArr3[max];
                iArr18[1] = iArr4[max];
                iArr18[2] = iArr5[max];
                int abs2 = i18 - Math.abs(i55);
                i57 = (iArr3[max] * abs2) + i57;
                i58 = (iArr4[max] * abs2) + i58;
                i59 = (iArr5[max] * abs2) + i59;
                if (i55 > 0) {
                    i63 += iArr18[0];
                    i64 += iArr18[1];
                    i65 += iArr18[2];
                } else {
                    i60 += iArr18[0];
                    i61 += iArr18[1];
                    i62 += iArr18[2];
                }
                if (i55 < i11) {
                    i56 += width;
                }
                i55++;
                i8 = i6;
            }
            int i66 = i6;
            int i67 = i54;
            int i68 = 0;
            while (i68 < height) {
                iArr17[i67] = (iArr17[i67] & (-16777216)) | (iArr7[i57] << 16) | (iArr7[i58] << 8) | iArr7[i59];
                int i69 = i57 - i60;
                int i70 = i58 - i61;
                int i71 = i59 - i62;
                int[] iArr19 = iArr16[((i66 - i6) + i13) % i13];
                int i72 = i60 - iArr19[0];
                int i73 = i61 - iArr19[1];
                int i74 = i62 - iArr19[2];
                int i75 = i68;
                if (i54 == 0) {
                    iArr6[i75] = Math.min(i75 + i18, i11) * width;
                }
                int i76 = iArr6[i75] + i54;
                int i77 = iArr3[i76];
                iArr19[0] = i77;
                int i78 = iArr4[i76];
                iArr19[1] = i78;
                int i79 = iArr5[i76];
                iArr19[2] = i79;
                int i80 = i63 + i77;
                int i81 = i64 + i78;
                int i82 = i65 + i79;
                i57 = i69 + i80;
                i58 = i70 + i81;
                i59 = i71 + i82;
                i66 = (i66 + 1) % i13;
                int[] iArr20 = iArr16[i66];
                int i83 = iArr20[0];
                i60 = i72 + i83;
                int i84 = iArr20[1];
                i61 = i73 + i84;
                int i85 = iArr20[2];
                i62 = i74 + i85;
                i63 = i80 - i83;
                i64 = i81 - i84;
                i65 = i82 - i85;
                i67 += width;
                i68 = i75 + 1;
            }
            i54++;
            i8 = i6;
        }
        bitmap.setPixels(iArr17, 0, width, 0, 0, width, height);
        return bitmap;
    }

    public static int W(int i6) {
        String str;
        int a6 = u.f.a(i6);
        if (a6 != 0) {
            int i7 = 1;
            if (a6 != 1) {
                i7 = 2;
                if (a6 != 2) {
                    i7 = 3;
                    if (a6 != 3) {
                        i7 = 4;
                        if (a6 != 4) {
                            if (a6 == 5) {
                                return 5;
                            }
                            StringBuilder sb = new StringBuilder("Could not convert ");
                            switch (i6) {
                                case 1:
                                    str = "ENQUEUED";
                                    break;
                                case 2:
                                    str = "RUNNING";
                                    break;
                                case 3:
                                    str = "SUCCEEDED";
                                    break;
                                case 4:
                                    str = "FAILED";
                                    break;
                                case 5:
                                    str = "BLOCKED";
                                    break;
                                case 6:
                                    str = "CANCELLED";
                                    break;
                                default:
                                    str = "null";
                                    break;
                            }
                            sb.append(str);
                            sb.append(" to int");
                            throw new IllegalArgumentException(sb.toString());
                        }
                    }
                }
            }
            return i7;
        }
        return 0;
    }

    public static void X(SmoothButton smoothButton, boolean z5) {
        int i6;
        int i7;
        if (smoothButton != null) {
            Context context = smoothButton.getContext();
            if (z5) {
                i6 = R.color.smooth_dialog_cancel_bg_dark;
            } else {
                i6 = R.color.smooth_dialog_cancel_bg_light;
            }
            smoothButton.setButtonBackgroundColor(android.support.v4.media.session.i.l(context, i6));
            if (z5) {
                i7 = R.color.smooth_dialog_accent_dark;
            } else {
                i7 = R.color.smooth_dialog_accent_light;
            }
            smoothButton.setTextColor(android.support.v4.media.session.i.l(context, i7));
        }
    }

    public static void Y(AppCompatCheckBox appCompatCheckBox, boolean z5) {
        int i6;
        int i7;
        if (appCompatCheckBox == null) {
            return;
        }
        if (z5) {
            i6 = R.drawable.smooth_checkbox_dark;
        } else {
            i6 = R.drawable.smooth_checkbox_light;
        }
        appCompatCheckBox.setButtonDrawable(i6);
        Context context = appCompatCheckBox.getContext();
        if (z5) {
            i7 = R.color.weather_config_text_primary_dark;
        } else {
            i7 = R.color.weather_config_text_primary_light;
        }
        appCompatCheckBox.setTextColor(android.support.v4.media.session.i.l(context, i7));
    }

    public static void Z(SmoothButton smoothButton, boolean z5, boolean z6) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (smoothButton == null) {
            return;
        }
        Context context = smoothButton.getContext();
        if (z5) {
            if (z6) {
                i8 = R.color.smooth_dialog_choice_selected_bg_dark;
            } else {
                i8 = R.color.smooth_dialog_choice_selected_bg_light;
            }
            smoothButton.setButtonBackgroundColor(android.support.v4.media.session.i.l(context, i8));
            if (z6) {
                i9 = R.color.smooth_dialog_accent_dark;
            } else {
                i9 = R.color.smooth_dialog_accent_light;
            }
            smoothButton.setTextColor(android.support.v4.media.session.i.l(context, i9));
            return;
        }
        if (z6) {
            i6 = R.color.smooth_dialog_input_bg_dark;
        } else {
            i6 = R.color.smooth_dialog_input_bg_light;
        }
        smoothButton.setButtonBackgroundColor(android.support.v4.media.session.i.l(context, i6));
        if (z6) {
            i7 = R.color.smooth_dialog_title_dark;
        } else {
            i7 = R.color.smooth_dialog_title_light;
        }
        smoothButton.setTextColor(android.support.v4.media.session.i.l(context, i7));
    }

    public static void a(Throwable th, Throwable th2) {
        I4.d.e(th, "<this>");
        I4.d.e(th2, "exception");
        if (th != th2) {
            Integer num = D4.a.f1029a;
            if (num != null && num.intValue() < 19) {
                Method method = C4.a.f758a;
                if (method != null) {
                    method.invoke(th, th2);
                    return;
                }
                return;
            }
            th.addSuppressed(th2);
        }
    }

    public static void a0(LinearLayoutRound linearLayoutRound, boolean z5) {
        int i6;
        if (linearLayoutRound != null) {
            Context context = linearLayoutRound.getContext();
            if (z5) {
                i6 = R.color.smooth_dialog_bg_dark;
            } else {
                i6 = R.color.smooth_dialog_bg_light;
            }
            linearLayoutRound.setBackgroundColor(android.support.v4.media.session.i.l(context, i6));
        }
    }

    public static void b(Dialog dialog, Context context, boolean z5) {
        Window window;
        int i6;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            Resources resources = context.getResources();
            window.setBackgroundDrawable(new ColorDrawable(0));
            TypedValue typedValue = new TypedValue();
            context.getResources().getValue(R.dimen.smooth_dialog_dim_amount, typedValue, true);
            window.setDimAmount(typedValue.getFloat());
            window.setGravity(17);
            if (z5) {
                i6 = 37;
            } else {
                i6 = 32;
            }
            window.setSoftInputMode(i6);
            float f6 = resources.getDisplayMetrics().widthPixels;
            TypedValue typedValue2 = new TypedValue();
            context.getResources().getValue(R.dimen.smooth_dialog_width_percent, typedValue2, true);
            int min = Math.min((int) (typedValue2.getFloat() * f6), resources.getDimensionPixelSize(R.dimen.smooth_dialog_max_width));
            if (min > 0) {
                window.setLayout(min, -2);
            }
        }
    }

    public static void b0(LinearLayoutRound linearLayoutRound, AppCompatEditText appCompatEditText, boolean z5) {
        int i6;
        int i7;
        if (linearLayoutRound != null) {
            Context context = linearLayoutRound.getContext();
            if (z5) {
                i7 = R.color.smooth_dialog_input_bg_dark;
            } else {
                i7 = R.color.smooth_dialog_input_bg_light;
            }
            linearLayoutRound.setBackgroundColor(android.support.v4.media.session.i.l(context, i7));
        }
        if (appCompatEditText != null) {
            Context context2 = appCompatEditText.getContext();
            if (z5) {
                i6 = R.color.smooth_dialog_title_dark;
            } else {
                i6 = R.color.smooth_dialog_title_light;
            }
            appCompatEditText.setTextColor(android.support.v4.media.session.i.l(context2, i6));
            appCompatEditText.setHintTextColor(android.support.v4.media.session.i.l(context2, R.color.smooth_dialog_hint));
        }
    }

    public static x4.i c(x4.i iVar) {
        x4.f fVar = iVar.f25076k;
        fVar.b();
        if (fVar.f25067s > 0) {
            return iVar;
        }
        return x4.i.f25075l;
    }

    public static void c0(TextView textView, boolean z5) {
        int i6;
        if (textView != null) {
            Context context = textView.getContext();
            if (z5) {
                i6 = R.color.smooth_dialog_message_dark;
            } else {
                i6 = R.color.smooth_dialog_message_light;
            }
            textView.setTextColor(android.support.v4.media.session.i.l(context, i6));
        }
    }

    public static androidx.appcompat.app.h d(Context context, int i6, CharSequence[] charSequenceArr, int i7, r rVar) {
        boolean z5;
        float f6;
        AttributeSet attributeSet = null;
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_smooth_single_choice, (ViewGroup) null);
        boolean F4 = F(context);
        a0((LinearLayoutRound) inflate.findViewById(R.id.dialog_root), F4);
        TextView textView = (TextView) inflate.findViewById(R.id.dialog_title);
        f0(textView, F4);
        textView.setText(i6);
        SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.btn_cancel);
        X(smoothButton, F4);
        E1.h hVar = new E1.h(context);
        androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
        dVar.f4885k = inflate;
        dVar.f4881f = true;
        androidx.appcompat.app.h f7 = hVar.f();
        M(f7);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.list_choices_container);
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_height);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_spacing);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_radius);
        int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.smooth_dialog_choice_item_padding_horizontal);
        float dimension = resources.getDimension(R.dimen.smooth_dialog_choice_text_size);
        int i8 = 0;
        while (i8 < charSequenceArr.length) {
            CharSequence charSequence = charSequenceArr[i8];
            if (i8 == i7) {
                z5 = true;
            } else {
                z5 = false;
            }
            SmoothButton smoothButton2 = new SmoothButton(context, attributeSet);
            smoothButton2.setRoundRadius(dimensionPixelSize3);
            smoothButton2.setTextSize(0, dimension);
            smoothButton2.setPadding(dimensionPixelSize4, 0, dimensionPixelSize4, 0);
            smoothButton2.setGravity(8388627);
            boolean z6 = z5;
            smoothButton2.setTypeface(smoothButton2.getTypeface(), z6 ? 1 : 0);
            if (z6) {
                f6 = dimension;
                charSequence = context.getString(R.string.smooth_dialog_choice_selected_format, charSequence);
            } else {
                f6 = dimension;
            }
            smoothButton2.setText(charSequence);
            Z(smoothButton2, z6, F4);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dimensionPixelSize);
            if (i8 < charSequenceArr.length - 1) {
                layoutParams.bottomMargin = dimensionPixelSize2;
            }
            smoothButton2.setOnClickListener(new I3.n(rVar, i8, f7, 0));
            linearLayout.addView(smoothButton2, layoutParams);
            i8++;
            dimension = f6;
            attributeSet = null;
        }
        smoothButton.setOnClickListener(new I3.k(f7, 1));
        f7.show();
        b(f7, context, false);
        return f7;
    }

    public static void d0(SmoothButton smoothButton, boolean z5) {
        int i6;
        if (smoothButton != null) {
            Context context = smoothButton.getContext();
            if (z5) {
                i6 = R.color.smooth_dialog_accent_dark;
            } else {
                i6 = R.color.smooth_dialog_accent_light;
            }
            smoothButton.setButtonBackgroundColor(android.support.v4.media.session.i.l(context, i6));
            smoothButton.setTextColor(android.support.v4.media.session.i.l(context, R.color.white));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0043 -> B:16:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static J0.e e(byte[] bArr) {
        Throwable th;
        ObjectInputStream objectInputStream;
        IOException e;
        J0.e eVar = new J0.e();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    try {
                        objectInputStream = new ObjectInputStream(byteArrayInputStream);
                        try {
                            for (int readInt = objectInputStream.readInt(); readInt > 0; readInt--) {
                                eVar.f1760a.add(new J0.d(objectInputStream.readBoolean(), Uri.parse(objectInputStream.readUTF())));
                            }
                            try {
                                objectInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                            byteArrayInputStream.close();
                        } catch (IOException e6) {
                            e = e6;
                            e.printStackTrace();
                            if (objectInputStream != null) {
                                try {
                                    objectInputStream.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            byteArrayInputStream.close();
                            return eVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (0 != 0) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        try {
                            byteArrayInputStream.close();
                            throw th;
                        } catch (IOException e9) {
                            e9.printStackTrace();
                            throw th;
                        }
                    }
                } catch (IOException e10) {
                    objectInputStream = null;
                    e = e10;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                    }
                    byteArrayInputStream.close();
                    throw th;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return eVar;
    }

    public static void e0(SeekBar seekBar, boolean z5) {
        Rect rect;
        int i6;
        if (seekBar != null) {
            Context context = seekBar.getContext();
            Drawable progressDrawable = seekBar.getProgressDrawable();
            if (progressDrawable != null) {
                rect = progressDrawable.copyBounds();
            } else {
                rect = null;
            }
            if (z5) {
                i6 = R.drawable.seekbar_progress_dark;
            } else {
                i6 = R.drawable.seekbar_progress;
            }
            Drawable drawable = context.getDrawable(i6);
            if (drawable != null) {
                if (rect != null && !rect.isEmpty()) {
                    drawable.setBounds(rect);
                }
                int progress = seekBar.getProgress();
                seekBar.setProgressDrawable(drawable);
                seekBar.setProgress(0);
                seekBar.setProgress(progress);
            }
        }
    }

    public static boolean f(H.d[] dVarArr, H.d[] dVarArr2) {
        if (dVarArr == null || dVarArr2 == null || dVarArr.length != dVarArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < dVarArr.length; i6++) {
            H.d dVar = dVarArr[i6];
            char c6 = dVar.f1416a;
            H.d dVar2 = dVarArr2[i6];
            if (c6 != dVar2.f1416a || dVar.f1417b.length != dVar2.f1417b.length) {
                return false;
            }
        }
        return true;
    }

    public static void f0(TextView textView, boolean z5) {
        int i6;
        if (textView != null) {
            Context context = textView.getContext();
            if (z5) {
                i6 = R.color.smooth_dialog_title_dark;
            } else {
                i6 = R.color.smooth_dialog_title_light;
            }
            textView.setTextColor(android.support.v4.media.session.i.l(context, i6));
        }
    }

    public static void g(String str, boolean z5) {
        if (z5) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void g0(ViewGroup viewGroup, boolean z5) {
        if (Build.VERSION.SDK_INT >= 29) {
            B.a.o(viewGroup, z5);
        } else if (f6762a) {
            try {
                B.a.o(viewGroup, z5);
            } catch (NoSuchMethodError unused) {
                f6762a = false;
            }
        }
    }

    public static void h(int i6) {
        if (i6 >= 0) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static void h0(Throwable th) {
        if (!(th instanceof VirtualMachineError)) {
            if (!(th instanceof ThreadDeath)) {
                if (!(th instanceof LinkageError)) {
                    return;
                } else {
                    throw ((LinkageError) th);
                }
            }
            throw ((ThreadDeath) th);
        }
        throw ((VirtualMachineError) th);
    }

    public static void i(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        throw new RuntimeException(str + ": glError " + glGetError);
    }

    public static ActionMode.Callback i0(ActionMode.Callback callback) {
        if ((callback instanceof R.j) && Build.VERSION.SDK_INT >= 26) {
            return ((R.j) callback).f2855a;
        }
        return callback;
    }

    public static void j(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new NullPointerException(str);
        }
    }

    public static ActionMode.Callback j0(ActionMode.Callback callback, TextView textView) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26 && i6 <= 27 && !(callback instanceof R.j) && callback != null) {
            return new R.j(callback, textView);
        }
        return callback;
    }

    public static float[] k(float[] fArr, int i6) {
        if (i6 >= 0) {
            int length = fArr.length;
            if (length >= 0) {
                int min = Math.min(i6, length);
                float[] fArr2 = new float[i6];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int k0(Bundle bundle) {
        char c6;
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (!TextUtils.isEmpty(string)) {
            switch (string.hashCode()) {
                case 1743582862:
                    if (string.equals("requester_type_0")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582863:
                    if (string.equals("requester_type_1")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582864:
                    if (string.equals("requester_type_2")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582865:
                    if (string.equals("requester_type_3")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582866:
                    if (string.equals("requester_type_4")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582867:
                    if (string.equals("requester_type_5")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582868:
                    if (string.equals("requester_type_6")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582869:
                    if (string.equals("requester_type_7")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1743582870:
                    if (string.equals("requester_type_8")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    return 1;
                case 1:
                    return 3;
                case 2:
                    return 4;
                case 3:
                    return 5;
                case 4:
                    return 6;
                case 5:
                    return 7;
                case 6:
                    return 8;
                case 7:
                    return 9;
                case '\b':
                    return 10;
            }
        }
        return 2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x007c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098 A[Catch: NumberFormatException -> 0x00ac, LOOP:3: B:25:0x006a->B:35:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00ac, blocks: (B:22:0x0056, B:25:0x006a, B:27:0x0070, B:31:0x007c, B:35:0x0098, B:39:0x009e, B:44:0x00b3, B:56:0x00b6), top: B:21:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e A[Catch: NumberFormatException -> 0x00ac, TryCatch #0 {NumberFormatException -> 0x00ac, blocks: (B:22:0x0056, B:25:0x006a, B:27:0x0070, B:31:0x007c, B:35:0x0098, B:39:0x009e, B:44:0x00b3, B:56:0x00b6), top: B:21:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3 A[Catch: NumberFormatException -> 0x00ac, TryCatch #0 {NumberFormatException -> 0x00ac, blocks: (B:22:0x0056, B:25:0x006a, B:27:0x0070, B:31:0x007c, B:35:0x0098, B:39:0x009e, B:44:0x00b3, B:56:0x00b6), top: B:21:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H.d[] l(String str) {
        int i6;
        String trim;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        while (i8 < str.length()) {
            while (i8 < str.length()) {
                char charAt = str.charAt(i8);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i8++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i9, i8).trim();
                    if (!trim.isEmpty()) {
                        if (trim.charAt(i7) != 'z' && trim.charAt(i7) != 'Z') {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i10 = 1;
                                int i11 = 0;
                                while (i10 < length) {
                                    boolean z5 = false;
                                    boolean z6 = false;
                                    boolean z7 = false;
                                    boolean z8 = false;
                                    for (int i12 = i10; i12 < trim.length(); i12++) {
                                        char charAt2 = trim.charAt(i12);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i12 != i10 && !z5) {
                                                            z5 = false;
                                                            z7 = true;
                                                            z8 = true;
                                                            break;
                                                        }
                                                        z5 = false;
                                                        break;
                                                    case '.':
                                                        if (!z6) {
                                                            z5 = false;
                                                            z6 = true;
                                                            break;
                                                        }
                                                        z5 = false;
                                                        z7 = true;
                                                        z8 = true;
                                                        break;
                                                    default:
                                                        z5 = false;
                                                        break;
                                                }
                                            } else {
                                                z5 = true;
                                            }
                                            if (!z7) {
                                                if (i10 < i12) {
                                                    fArr2[i11] = Float.parseFloat(trim.substring(i10, i12));
                                                    i11++;
                                                }
                                                if (!z8) {
                                                    i10 = i12;
                                                } else {
                                                    i10 = i12 + 1;
                                                }
                                            }
                                        }
                                        z5 = false;
                                        z7 = true;
                                        if (!z7) {
                                        }
                                    }
                                    if (i10 < i12) {
                                    }
                                    if (!z8) {
                                    }
                                }
                                fArr = k(fArr2, i11);
                                i7 = 0;
                            } catch (NumberFormatException e) {
                                throw new RuntimeException(AbstractC1854a.o("error in parsing \"", trim, "\""), e);
                            }
                        } else {
                            fArr = new float[i7];
                        }
                        arrayList.add(new H.d(trim.charAt(i7), fArr));
                    }
                    i9 = i8;
                    i8++;
                    i7 = 0;
                }
                i8++;
            }
            trim = str.substring(i9, i8).trim();
            if (!trim.isEmpty()) {
            }
            i9 = i8;
            i8++;
            i7 = 0;
        }
        if (i8 - i9 == 1 && i9 < str.length()) {
            i6 = 0;
            arrayList.add(new H.d(str.charAt(i9), new float[0]));
        } else {
            i6 = 0;
        }
        return (H.d[]) arrayList.toArray(new H.d[i6]);
    }

    public static Object l0(Context context, Callable callable) {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return callable.call();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th) {
            E1.k.f();
            C0363Sb.b(context).c("StrictModeUtil.runWithLaxStrictMode", th);
            return null;
        }
    }

    public static Path m(String str) {
        Path path = new Path();
        try {
            K(l(str), path);
            return path;
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing ".concat(str), e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String m0(String str) {
        char c6;
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str.hashCode()) {
            case 1743582862:
                if (str.equals("requester_type_0")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582863:
                if (str.equals("requester_type_1")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582864:
                if (str.equals("requester_type_2")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582865:
                if (str.equals("requester_type_3")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582866:
                if (str.equals("requester_type_4")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582867:
                if (str.equals("requester_type_5")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582868:
                if (str.equals("requester_type_6")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582869:
                if (str.equals("requester_type_7")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 1743582870:
                if (str.equals("requester_type_8")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                return "0";
            case 1:
                return "1";
            case 2:
                return "2";
            case 3:
                return "3";
            case 4:
                return "4";
            case 5:
                return "5";
            case 6:
                return "6";
            case 7:
                return "7";
            case '\b':
                return "8";
            default:
                return str;
        }
    }

    public static H.d[] n(H.d[] dVarArr) {
        H.d[] dVarArr2 = new H.d[dVarArr.length];
        for (int i6 = 0; i6 < dVarArr.length; i6++) {
            dVarArr2[i6] = new H.d(dVarArr[i6]);
        }
        return dVarArr2;
    }

    public static String n0(V0 v02) {
        Bundle bundle;
        if (v02 != null && (bundle = v02.f348m) != null) {
            return bundle.getString("query_info_type");
        }
        return "unspecified";
    }

    public static void o(String str, Bundle bundle) {
        if (bundle.containsKey(str)) {
        } else {
            throw new IllegalArgumentException("Bundle must contain ".concat(str));
        }
    }

    public static void o0(C1007nl c1007nl, String str, Pair... pairArr) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.o6)).booleanValue()) {
            return;
        }
        AbstractC0257Bd.f7309a.execute(new B3.g(c1007nl, str, pairArr, 6, false));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, com.google.android.gms.internal.ads.e] */
    public static C0584e p(RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length();
        long j6 = length - 22;
        long j7 = 0;
        if (j6 >= 0) {
            long j8 = length - 65558;
            if (j8 >= 0) {
                j7 = j8;
            }
            int reverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(j6);
                if (randomAccessFile.readInt() == reverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    ?? obj = new Object();
                    obj.f11930b = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                    obj.f11929a = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                    return obj;
                }
                j6--;
            } while (j6 >= j7);
            throw new ZipException("End Of Central Directory signature not found");
        }
        throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
    }

    public static int p0(Iq iq) {
        if (iq.f8789r) {
            return 2;
        }
        V0 v02 = iq.f8777d;
        N n2 = v02.f338C;
        String str = v02.f343H;
        if (n2 == null && str == null) {
            return 1;
        }
        if (n2 != null && str != null) {
            return 5;
        }
        if (n2 != null) {
            return 3;
        }
        return 4;
    }

    public static String q(String str) {
        I4.d.e(str, "tzId");
        T1.j jVar = DigitalClockView.f19513p0;
        return T1.j.m(str);
    }

    public static void t() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        stackTraceElement.getFileName();
        stackTraceElement.getLineNumber();
    }

    public static String u(Context context, int i6) {
        if (i6 != -1) {
            try {
                return context.getResources().getResourceEntryName(i6);
            } catch (Exception unused) {
                return Up.j(i6, "?");
            }
        }
        return "UNKNOWN";
    }

    public static String v(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static M.c x(P p5) {
        int i6;
        int i7;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            return new M.c(x.k(p5));
        }
        TextPaint textPaint = new TextPaint(p5.getPaint());
        boolean z5 = false;
        if (i8 >= 23) {
            i6 = 1;
            i7 = 1;
        } else {
            i6 = 0;
            i7 = 0;
        }
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        if (i8 >= 23) {
            i6 = D.c.b(p5);
            i7 = D.c.e(p5);
        }
        if (p5.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i8 >= 28 && (p5.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(x.c(v.c(p5.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        } else {
            if (p5.getLayoutDirection() == 1) {
                z5 = true;
            }
            switch (p5.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z5) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    }
                    break;
            }
        }
        return new M.c(textPaint, textDirectionHeuristic, i6, i7);
    }

    public static void y(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int z(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "Could not convert ", " to BackoffPolicy"));
    }

    public abstract boolean H(Class cls);

    public abstract Method r(Class cls, Field field);

    public abstract Constructor s(Class cls);

    public abstract String[] w(Class cls);
}
