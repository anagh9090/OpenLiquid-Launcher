package P2;

import B1.InterfaceC0005a;
import Z0.y;
import a1.InterfaceC0151a;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import b1.C0220g;
import c3.AbstractC0230c;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.Ri;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import t1.InterfaceC2122a;

/* loaded from: classes.dex */
public class e implements E1.e, H1.c, InterfaceC2122a, Z2.n, InterfaceC0151a {

    /* renamed from: l, reason: collision with root package name */
    public static e f2402l;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2403k;

    public /* synthetic */ e(int i6) {
        this.f2403k = i6;
    }

    public static final float g(int i6, float f6) {
        float random;
        float f7 = i6;
        double random2 = (float) Math.random();
        if (random2 > 0.18d) {
            if (random2 > 0.26d) {
                random = Math.abs(((float) Math.random()) - 0.6f);
            } else {
                random = Math.abs(((float) Math.random()) - 0.3f);
            }
        } else {
            random = (float) Math.random();
        }
        return (f7 * random) - (f6 * 2);
    }

    public static String h(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public static Path j(float f6, float f7, float f8, float f9) {
        Path path = new Path();
        path.moveTo(f6, f7);
        path.lineTo(f8, f9);
        return path;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean k(Z.b bVar, Editable editable, int i6, int i7, boolean z5) {
        int min;
        if (editable != null && i6 >= 0 && i7 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z5) {
                    int max = Math.max(i6, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z6 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z6) {
                                        selectionStart = 0;
                                    }
                                } else {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z6) {
                                        break;
                                    }
                                    if (Character.isSurrogate(charAt)) {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z6 = true;
                                    } else {
                                        max--;
                                    }
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i7, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z7 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z7) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z7 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i6, 0);
                    min = Math.min(selectionEnd + i7, editable.length());
                }
                androidx.emoji2.text.s[] sVarArr = (androidx.emoji2.text.s[]) editable.getSpans(selectionStart, min, androidx.emoji2.text.s.class);
                if (sVarArr != null && sVarArr.length > 0) {
                    for (androidx.emoji2.text.s sVar : sVarArr) {
                        int spanStart = editable.getSpanStart(sVar);
                        int spanEnd = editable.getSpanEnd(sVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    bVar.beginBatchEdit();
                    editable.delete(max3, min2);
                    bVar.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static final void l(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z5) {
        D1.n nVar;
        if (adOverlayInfoParcel.f6943u == 4 && adOverlayInfoParcel.f6935m == null) {
            InterfaceC0005a interfaceC0005a = adOverlayInfoParcel.f6934l;
            if (interfaceC0005a != null) {
                interfaceC0005a.y();
            }
            Ri ri = adOverlayInfoParcel.f6930E;
            if (ri != null) {
                ri.j0();
            }
            Activity d6 = adOverlayInfoParcel.f6936n.d();
            D1.c cVar = adOverlayInfoParcel.f6933k;
            if (cVar != null && cVar.f856t && d6 != null) {
                context = d6;
            }
            T1.j jVar = A1.r.f67A.f68a;
            if (cVar != null) {
                nVar = cVar.f855s;
            } else {
                nVar = null;
            }
            T1.j.u(context, cVar, adOverlayInfoParcel.f6941s, nVar);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.f6945w.f1053n);
        intent.putExtra("shouldCallOnOverlayOpened", z5);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        J j6 = A1.r.f67A.f70c;
        J.p(context, intent);
    }

    @Override // a1.InterfaceC0151a
    public Bitmap a(int i6, int i7, Bitmap.Config config) {
        return Bitmap.createBitmap(i6, i7, config);
    }

    @Override // a1.InterfaceC0151a
    public Bitmap b(int i6, int i7, Bitmap.Config config) {
        return Bitmap.createBitmap(i6, i7, config);
    }

    @Override // a1.InterfaceC0151a
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // E1.e
    public boolean e(String str) {
        new E1.d(0, str).start();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Z2.n i(TypeToken typeToken) {
        Z2.n nVar;
        String str;
        Z2.n jVar;
        int i6 = 20;
        int i7 = 19;
        int i8 = 17;
        int i9 = 1;
        int i10 = 18;
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        Map map = Collections.EMPTY_MAP;
        if (map.get(type) == null) {
            if (map.get(rawType) == null) {
                Z2.n nVar2 = null;
                if (EnumSet.class.isAssignableFrom(rawType)) {
                    nVar = new Z2.e(type);
                } else if (rawType == EnumMap.class) {
                    nVar = new R0.f(23, type);
                } else {
                    nVar = null;
                }
                if (nVar != null) {
                    return nVar;
                }
                List list = Collections.EMPTY_LIST;
                Z2.d.e();
                if (!Modifier.isAbstract(rawType.getModifiers())) {
                    try {
                        Constructor declaredConstructor = rawType.getDeclaredConstructor(null);
                        com.bumptech.glide.d dVar = AbstractC0230c.f6734a;
                        try {
                            declaredConstructor.setAccessible(true);
                            str = null;
                        } catch (Exception e) {
                            str = "Failed making constructor '" + AbstractC0230c.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                        }
                        if (str != null) {
                            jVar = new E1.g(str, 2);
                        } else {
                            jVar = new I0.j(i10, declaredConstructor);
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    if (jVar == null) {
                        return jVar;
                    }
                    if (Collection.class.isAssignableFrom(rawType)) {
                        if (SortedSet.class.isAssignableFrom(rawType)) {
                            nVar2 = new T1.j(16);
                        } else if (Set.class.isAssignableFrom(rawType)) {
                            nVar2 = new e(i8);
                        } else if (Queue.class.isAssignableFrom(rawType)) {
                            nVar2 = new T1.j(i8);
                        } else {
                            nVar2 = new e(i10);
                        }
                    } else if (Map.class.isAssignableFrom(rawType)) {
                        if (ConcurrentNavigableMap.class.isAssignableFrom(rawType)) {
                            nVar2 = new T1.j(i10);
                        } else if (ConcurrentMap.class.isAssignableFrom(rawType)) {
                            nVar2 = new e(i7);
                        } else if (SortedMap.class.isAssignableFrom(rawType)) {
                            nVar2 = new T1.j(i7);
                        } else if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                            nVar2 = new e(i6);
                        } else {
                            nVar2 = new T1.j(i6);
                        }
                    }
                    if (nVar2 != null) {
                        return nVar2;
                    }
                    String h6 = h(rawType);
                    if (h6 != null) {
                        return new E1.g(h6, i9);
                    }
                    return new R0.f(22, rawType);
                }
                jVar = null;
                if (jVar == null) {
                }
            } else {
                throw new ClassCastException();
            }
        } else {
            throw new ClassCastException();
        }
    }

    @Override // t1.InterfaceC2122a
    public Object p() {
        switch (this.f2403k) {
            case 16:
                return new y();
            default:
                try {
                    return new C0220g(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
        }
    }

    public String toString() {
        switch (this.f2403k) {
            case C0898l7.zzm /* 21 */:
                return Collections.EMPTY_MAP.toString();
            default:
                return super.toString();
        }
    }

    @Override // Z2.n
    public Object v() {
        switch (this.f2403k) {
            case 17:
                return new LinkedHashSet();
            case 18:
                return new ArrayList();
            case 19:
                return new ConcurrentHashMap();
            default:
                return new LinkedHashMap();
        }
    }

    public /* synthetic */ e(int i6, Object obj) {
        this.f2403k = i6;
    }

    public e(int[] iArr, ValueAnimator valueAnimator) {
        this.f2403k = 8;
    }

    @Override // a1.InterfaceC0151a
    public void f() {
    }

    @Override // a1.InterfaceC0151a
    public void d(int i6) {
    }
}
