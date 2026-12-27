package e5;

import B1.r;
import E1.k;
import I0.c;
import I0.f;
import I0.m;
import J0.n;
import J0.o;
import O.F;
import O.I;
import O.S;
import O.Y;
import P2.g;
import P4.C0104l;
import R.d;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.PreferenceManager;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.widget.EdgeEffect;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0491bt;
import com.google.android.gms.internal.ads.C0534ct;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1454xt;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.Up;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.X2;
import e2.e;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import l4.AbstractC1894a;
import m.P0;
import o4.C1992c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s0.l;

/* loaded from: classes.dex */
public abstract class b implements Y {
    public static boolean A(String str) {
        I0.b bVar = m.f1538a;
        Set<f> unmodifiableSet = Collections.unmodifiableSet(c.f1528c);
        HashSet hashSet = new HashSet();
        for (f fVar : unmodifiableSet) {
            if (((c) fVar).f1529a.equals(str)) {
                hashSet.add(fVar);
            }
        }
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                c cVar = (c) ((f) it.next());
                if (cVar.a() || cVar.b()) {
                    return true;
                }
            }
            return false;
        }
        throw new RuntimeException("Unknown feature ".concat(str));
    }

    public static boolean B(Context context) {
        if (context.getResources().getConfiguration().fontScale >= 1.3f) {
            return true;
        }
        return false;
    }

    public static int C(int i6, float f6, int i7) {
        return H.a.g(H.a.i(i7, Math.round(Color.alpha(i7) * f6)), i6);
    }

    public static float D(EdgeEffect edgeEffect, float f6, float f7) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.c(edgeEffect, f6, f7);
        }
        R.c.a(edgeEffect, f6, f7);
        return f6;
    }

    public static void E(View view, Bundle bundle) {
        X2 x2;
        if (view == null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent != null && (parent instanceof View); parent = parent.getParent()) {
            if (parent instanceof X2) {
                x2 = (X2) parent;
                break;
            }
        }
        x2 = null;
        if (x2 != null) {
            x2.D(view, bundle);
        } else {
            WeakReference weakReference = T1.f17362h;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [O.F, Y.b] */
    public static Y.b F(MappedByteBuffer mappedByteBuffer) {
        long j6;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i6 = duplicate.getShort() & 65535;
        if (i6 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    int i8 = duplicate.getInt();
                    duplicate.position(duplicate.position() + 4);
                    j6 = duplicate.getInt() & 4294967295L;
                    duplicate.position(duplicate.position() + 4);
                    if (1835365473 == i8) {
                        break;
                    }
                    i7++;
                } else {
                    j6 = -1;
                    break;
                }
            }
            if (j6 != -1) {
                duplicate.position(duplicate.position() + ((int) (j6 - duplicate.position())));
                duplicate.position(duplicate.position() + 12);
                long j7 = duplicate.getInt() & 4294967295L;
                for (int i9 = 0; i9 < j7; i9++) {
                    int i10 = duplicate.getInt();
                    long j8 = duplicate.getInt() & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i10 || 1701669481 == i10) {
                        duplicate.position((int) (j8 + j6));
                        ?? f6 = new F();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        f6.f2205n = duplicate;
                        f6.f2202k = position;
                        int i11 = position - duplicate.getInt(position);
                        f6.f2203l = i11;
                        f6.f2204m = ((ByteBuffer) f6.f2205n).getShort(i11);
                        return f6;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static boolean G(Parcel parcel, int i6) {
        W(parcel, i6, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static IBinder H(Parcel parcel, int i6) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + K5);
        return readStrongBinder;
    }

    public static int I(Parcel parcel, int i6) {
        W(parcel, i6, 4);
        return parcel.readInt();
    }

    public static long J(Parcel parcel, int i6) {
        W(parcel, i6, 8);
        return parcel.readLong();
    }

    public static int K(Parcel parcel, int i6) {
        if ((i6 & (-65536)) != -65536) {
            return (char) (i6 >> 16);
        }
        return parcel.readInt();
    }

    public static void L(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = textInputLayout.getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = i.R(drawable).mutate();
            mutate.setTintList(ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public static void M(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean z5;
        WeakHashMap weakHashMap = S.f2213a;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z6 = false;
        int i6 = 1;
        if (onLongClickListener != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (hasOnClickListeners || z5) {
            z6 = true;
        }
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z5);
        if (!z6) {
            i6 = 2;
        }
        checkableImageButton.setImportantForAccessibility(i6);
    }

    public static void N(androidx.constraintlayout.widget.a aVar, View view, float[] fArr) {
        boolean z5;
        Class<?> cls = view.getClass();
        String str = "set" + aVar.f5604b;
        try {
            int a6 = u.f.a(aVar.f5605c);
            Class<?> cls2 = Integer.TYPE;
            Class<?> cls3 = Float.TYPE;
            switch (a6) {
                case 0:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 1:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((f((int) (fArr[3] * 255.0f)) << 24) | (f((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (f((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | f((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int f6 = (f((int) (fArr[3] * 255.0f)) << 24) | (f((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (f((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | f((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(f6);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    throw new RuntimeException("unable to interpolate strings " + aVar.f5604b);
                case 5:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] > 0.5f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z5));
                    return;
                case 6:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException unused) {
            com.bumptech.glide.d.v(view);
        } catch (NoSuchMethodException unused2) {
            com.bumptech.glide.d.v(view);
        } catch (InvocationTargetException unused3) {
            com.bumptech.glide.d.v(view);
        }
    }

    public static void O(View view, g gVar) {
        F2.a aVar = gVar.f2426k.f2405b;
        if (aVar != null && aVar.f1200a) {
            float f6 = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap weakHashMap = S.f2213a;
                f6 += I.e((View) parent);
            }
            P2.f fVar = gVar.f2426k;
            if (fVar.f2413l != f6) {
                fVar.f2413l = f6;
                gVar.n();
            }
        }
    }

    public static void P(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setTooltipText(charSequence);
            return;
        }
        P0 p02 = P0.f22448t;
        if (p02 != null && p02.f22450k == view) {
            P0.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            P0 p03 = P0.f22449u;
            if (p03 != null && p03.f22450k == view) {
                p03.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new P0(view, charSequence);
    }

    public static void Q(Parcel parcel, int i6) {
        parcel.setDataPosition(parcel.dataPosition() + K(parcel, i6));
    }

    public static int U(Parcel parcel) {
        int readInt = parcel.readInt();
        int K5 = K(parcel, readInt);
        char c6 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c6 == 20293) {
            int i6 = K5 + dataPosition;
            if (i6 >= dataPosition && i6 <= parcel.dataSize()) {
                return i6;
            }
            throw new C0104l(Up.i(dataPosition, i6, "Size read is invalid start=", " end="), parcel);
        }
        throw new C0104l("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bundle V(Context context, String str) {
        JSONArray jSONArray;
        int i6;
        Object obj;
        SharedPreferences sharedPreferences;
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException unused) {
                k.j(3);
            }
            if (jSONArray != null) {
                return Bundle.EMPTY;
            }
            Bundle bundle = new Bundle();
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i7);
                String optString = optJSONObject.optString("bk");
                String optString2 = optJSONObject.optString("sk");
                int optInt = optJSONObject.optInt("type", -1);
                if (optInt != 0) {
                    if (optInt != 1) {
                        if (optInt != 2) {
                            i6 = 0;
                        } else {
                            i6 = 3;
                        }
                    } else {
                        i6 = 2;
                    }
                } else {
                    i6 = 1;
                }
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && i6 != 0) {
                    List v5 = Cl.q(new C1454xt('/')).v(optString2);
                    if (v5.size() > 2 || v5.isEmpty()) {
                        obj = null;
                    } else {
                        if (v5.size() == 1) {
                            sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                            str2 = (String) v5.get(0);
                        } else {
                            sharedPreferences = context.getSharedPreferences((String) v5.get(0), 0);
                            str2 = (String) v5.get(1);
                        }
                        obj = sharedPreferences.getAll().get(str2);
                    }
                    if (obj != null) {
                        int i8 = i6 - 1;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (obj instanceof Boolean) {
                                    bundle.putBoolean(optString, ((Boolean) obj).booleanValue());
                                }
                            } else if (obj instanceof Integer) {
                                bundle.putInt(optString, ((Integer) obj).intValue());
                            } else if (obj instanceof Long) {
                                bundle.putLong(optString, ((Long) obj).longValue());
                            } else if (obj instanceof Float) {
                                bundle.putFloat(optString, ((Float) obj).floatValue());
                            }
                        } else if (obj instanceof String) {
                            bundle.putString(optString, (String) obj);
                        }
                    }
                }
            }
            return bundle;
        }
        jSONArray = null;
        if (jSONArray != null) {
        }
    }

    public static void W(Parcel parcel, int i6, int i7) {
        int K5 = K(parcel, i6);
        if (K5 == i7) {
            return;
        }
        throw new C0104l(Up.q(Up.r("Expected size ", i7, " got ", K5, " (0x"), Integer.toHexString(K5), ")"), parcel);
    }

    public static void X(Context context) {
        C1161r7 c1161r7 = AbstractC1293u7.B5;
        r rVar = r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && context != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
        try {
            C0491bt f6 = C0491bt.f(context);
            C0534ct g = C0534ct.g(context);
            f6.g();
            synchronized (C0491bt.class) {
                f6.d(true);
            }
            g.h();
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.J2)).booleanValue()) {
                g.f11263f.e("paidv2_publisher_option");
            }
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14469K2)).booleanValue()) {
                g.f11263f.e("paidv2_user_option");
            }
        } catch (IOException e) {
            A1.r.f67A.g.i("clearStorageOnIdlessMode", e);
        }
    }

    public static void d(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = i.R(drawable).mutate();
            if (colorStateList != null && colorStateList.isStateful()) {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            } else {
                drawable.setTintList(colorStateList);
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static Object e(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static int f(int i6) {
        int i7 = (i6 & (~(i6 >> 31))) - 255;
        return (i7 & (i7 >> 31)) + 255;
    }

    public static Bundle g(Parcel parcel, int i6) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + K5);
        return readBundle;
    }

    public static byte[] h(Parcel parcel, int i6) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + K5);
        return createByteArray;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, e2.e] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, e2.e] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, e2.e] */
    public static e i(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                return new Object();
            }
            return new Object();
        }
        return new Object();
    }

    public static Parcelable j(Parcel parcel, int i6, Parcelable.Creator creator) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + K5);
        return parcelable;
    }

    public static String k(Parcel parcel, int i6) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + K5);
        return readString;
    }

    public static String[] l(Parcel parcel, int i6) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + K5);
        return createStringArray;
    }

    public static ArrayList m(Parcel parcel, int i6) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + K5);
        return createStringArrayList;
    }

    public static Object[] n(Parcel parcel, int i6, Parcelable.Creator creator) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + K5);
        return createTypedArray;
    }

    public static ArrayList o(Parcel parcel, int i6, Parcelable.Creator creator) {
        int K5 = K(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (K5 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + K5);
        return createTypedArrayList;
    }

    public static final l p(Context context, Class cls, String str) {
        I4.d.e(context, "context");
        for (int i6 = 0; i6 < str.length(); i6++) {
            char charAt = str.charAt(i6);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return new l(context, cls, str);
            }
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }

    public static boolean q(String str, String str2) {
        I4.d.e(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                if (i6 < str.length()) {
                    char charAt = str.charAt(i6);
                    int i9 = i8 + 1;
                    if (i8 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt == '(') {
                        i7++;
                    } else if (charAt == ')' && i7 - 1 == 0 && i8 != str.length() - 1) {
                        break;
                    }
                    i6++;
                    i8 = i9;
                } else if (i7 == 0) {
                    String substring = str.substring(1, str.length() - 1);
                    I4.d.d(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return I4.d.a(O4.g.t0(substring).toString(), str2);
                }
            }
        }
        return false;
    }

    public static void s(Parcel parcel, int i6) {
        if (parcel.dataPosition() == i6) {
        } else {
            throw new C0104l(Up.j(i6, "Overread allowed size end="), parcel);
        }
    }

    public static int t(int i6, View view) {
        return e.L(i6, view.getContext(), view.getClass().getCanonicalName());
    }

    public static int u(Context context, int i6, int i7) {
        TypedValue K5 = e.K(context, i6);
        if (K5 != null) {
            return K5.data;
        }
        return i7;
    }

    public static ColorStateList v(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        ColorStateList p5;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0 && (p5 = c2.a.p(context, resourceId)) != null) {
            return p5;
        }
        return typedArray.getColorStateList(i6);
    }

    public static ColorStateList w(Context context, g2.e eVar, int i6) {
        int resourceId;
        ColorStateList p5;
        TypedArray typedArray = (TypedArray) eVar.f21498m;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0 && (p5 = c2.a.p(context, resourceId)) != null) {
            return p5;
        }
        return eVar.s(i6);
    }

    public static SharedPreferences x(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public static float y(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.b(edgeEffect);
        }
        return 0.0f;
    }

    public static Drawable z(Context context, TypedArray typedArray, int i6) {
        int resourceId;
        Drawable q5;
        if (typedArray.hasValue(i6) && (resourceId = typedArray.getResourceId(i6, 0)) != 0 && (q5 = c2.a.q(context, resourceId)) != null) {
            return q5;
        }
        return typedArray.getDrawable(i6);
    }

    public void R(f4.b bVar) {
        try {
            S(bVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    public abstract void S(f4.b bVar);

    public C1992c T(f4.e eVar) {
        AbstractC1894a.a(eVar, "scheduler is null");
        return new C1992c(this, eVar);
    }

    public void r(o oVar) {
        List singletonList = Collections.singletonList(oVar);
        K0.m mVar = (K0.m) this;
        if (!singletonList.isEmpty()) {
            K0.e eVar = new K0.e(mVar, singletonList);
            if (!eVar.f1827m) {
                mVar.f1847n.o(new R0.d(eVar));
                return;
            } else {
                n c6 = n.c();
                TextUtils.join(", ", eVar.f1825k);
                c6.f(new Throwable[0]);
                return;
            }
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // O.Y
    public void b() {
    }

    @Override // O.Y
    public void c() {
    }
}
