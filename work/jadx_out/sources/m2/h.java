package m2;

import B1.InterfaceC0045u0;
import J0.p;
import J0.r;
import J0.s;
import O.C0083p;
import P4.C0104l;
import T4.G;
import T4.I;
import T4.J;
import T4.t;
import Z0.C;
import Z0.z;
import a1.InterfaceC0151a;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.B;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.K;
import androidx.lifecycle.L;
import androidx.lifecycle.M;
import androidx.work.impl.WorkDatabase_Impl;
import b1.C0220g;
import com.google.android.gms.ads.internal.util.x;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.C0515ca;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.J3;
import com.google.android.gms.internal.ads.K3;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.C1616t;
import com.luutinhit.launcher6.leftpage.widgets.CalendarWidget;
import com.luutinhit.launcher6.util.BlurSourceFrameLayout;
import d0.C1698a;
import d0.C1699b;
import e0.C1726a;
import e3.C1732a;
import g1.C1753b;
import g1.C1755d;
import h4.InterfaceC1795b;
import h5.C1807k;
import h5.C1816u;
import h5.InterfaceC1801e;
import h5.InterfaceC1802f;
import h5.InterfaceC1806j;
import h5.U;
import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m3.C1956d;
import m3.q;
import n.C1966b;
import r.AbstractC2043i;
import r.C2039e;
import r.C2042h;
import r.C2044j;
import r.C2045k;
import r0.e0;
import r0.k0;
import r0.n0;
import t1.AbstractC2125d;
import t1.C2123b;
import w3.C2189k;
import w3.P;

/* loaded from: classes.dex */
public final class h implements s, com.bumptech.glide.load.data.d, J3, q, f4.b, X0.l, InterfaceC1801e, InterfaceC1806j {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22686k;

    /* renamed from: l, reason: collision with root package name */
    public Object f22687l;

    /* renamed from: m, reason: collision with root package name */
    public Object f22688m;

    public /* synthetic */ h(int i6, Object obj, Object obj2) {
        this.f22686k = i6;
        this.f22688m = obj;
        this.f22687l = obj2;
    }

    public static h g0() {
        return new h(2, new C0515ca(18), new C0515ca(17));
    }

    public static boolean q(Editable editable, KeyEvent keyEvent, boolean z5) {
        androidx.emoji2.text.s[] sVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (sVarArr = (androidx.emoji2.text.s[]) editable.getSpans(selectionStart, selectionEnd, androidx.emoji2.text.s.class)) != null && sVarArr.length > 0) {
                for (androidx.emoji2.text.s sVar : sVarArr) {
                    int spanStart = editable.getSpanStart(sVar);
                    int spanEnd = editable.getSpanEnd(sVar);
                    if ((z5 && spanStart == selectionStart) || ((!z5 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // m3.q
    public /* synthetic */ boolean A() {
        return false;
    }

    public void B(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.B(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // h5.InterfaceC1801e
    public Object C(C1816u c1816u) {
        Executor executor = (Executor) this.f22688m;
        if (executor == null) {
            return c1816u;
        }
        return new C1807k(executor, c1816u);
    }

    public void D(boolean z5) {
        B b2 = (B) this.f22688m;
        FragmentActivity fragmentActivity = b2.f6019n.f6214l;
        androidx.fragment.app.o oVar = b2.f6021p;
        if (oVar != null) {
            oVar.o().f6016k.D(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // m3.q
    public long E() {
        return ((BlurSourceFrameLayout) this.f22687l).getContentGeneration();
    }

    public void F(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.F(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // m3.q
    public boolean G() {
        boolean hasDisplayList;
        com.luutinhit.launcher6.appslibrary.e eVar;
        if (P.f()) {
            com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f22688m;
            if (nVar.f17724G) {
                if (!nVar.P() || (eVar = nVar.f17728K) == null || !eVar.c()) {
                    int i6 = Build.VERSION.SDK_INT;
                    BlurSourceFrameLayout blurSourceFrameLayout = (BlurSourceFrameLayout) this.f22687l;
                    if (i6 >= 31) {
                        C2189k c2189k = blurSourceFrameLayout.f19206k;
                        if (c2189k != null && c2189k.e) {
                            hasDisplayList = c2189k.f24793a.hasDisplayList();
                            if (hasDisplayList) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    blurSourceFrameLayout.getClass();
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void H(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.H(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void I(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.I(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void J(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.J(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void K(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.K(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void L(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.L(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void M(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.M(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void N(String str, PrintWriter printWriter) {
        C2045k c2045k = ((C1726a) this.f22688m).f21261c;
        if (c2045k.f23578m > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (c2045k.f23578m > 0) {
                if (c2045k.f23577l[0] == null) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(c2045k.f23576k[0]);
                    printWriter.print(": ");
                    throw null;
                }
                throw new ClassCastException();
            }
        }
    }

    public void O(int i6) {
        int[] iArr = (int[]) this.f22687l;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i6, 10) + 1];
            this.f22687l = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i6 >= iArr.length) {
            int length = iArr.length;
            while (length <= i6) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f22687l = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f22687l;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public void P(int i6) {
        ArrayList arrayList = (ArrayList) this.f22688m;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((k0) ((ArrayList) this.f22688m).get(size)).f23770k >= i6) {
                    ((ArrayList) this.f22688m).remove(size);
                }
            }
        }
        V(i6);
    }

    public ArrayList Q(String str) {
        s0.n g = s0.n.g(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            g.h(1);
        } else {
            g.f(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f22687l;
        workDatabase_Impl.b();
        Cursor l2 = workDatabase_Impl.l(g);
        try {
            ArrayList arrayList = new ArrayList(l2.getCount());
            while (l2.moveToNext()) {
                arrayList.add(l2.getString(0));
            }
            return arrayList;
        } finally {
            l2.close();
            g.j();
        }
    }

    public k0 R(int i6, int i7, int i8) {
        ArrayList arrayList = (ArrayList) this.f22688m;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                k0 k0Var = (k0) ((ArrayList) this.f22688m).get(i9);
                int i10 = k0Var.f23770k;
                if (i10 < i7) {
                    if (i10 >= i6 && (i8 == 0 || k0Var.f23771l == i8 || k0Var.f23773n)) {
                        return k0Var;
                    }
                } else {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public k0 S(int i6) {
        ArrayList arrayList = (ArrayList) this.f22688m;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                k0 k0Var = (k0) ((ArrayList) this.f22688m).get(size);
                if (k0Var.f23770k == i6) {
                    return k0Var;
                }
            }
            return null;
        }
        return null;
    }

    public String T(X0.f fVar) {
        String str;
        synchronized (((x) this.f22687l)) {
            str = (String) ((x) this.f22687l).c(fVar);
        }
        if (str == null) {
            str = n(fVar);
        }
        synchronized (((x) this.f22687l)) {
            ((x) this.f22687l).f(fVar, str);
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
    
        if (r6 >= r7) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean U(CharSequence charSequence, int i6, int i7, androidx.emoji2.text.k kVar) {
        short s4;
        boolean z5;
        int i8;
        if (kVar.f5973c == 0) {
            androidx.emoji2.text.l lVar = (androidx.emoji2.text.l) this.f22688m;
            Y.a b2 = kVar.b();
            int a6 = b2.a(8);
            if (a6 != 0) {
                s4 = ((ByteBuffer) b2.f2205n).getShort(a6 + b2.f2202k);
            } else {
                s4 = 0;
            }
            lVar.getClass();
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 23 || s4 <= i9) {
                ThreadLocal threadLocal = androidx.emoji2.text.l.f5974b;
                if (threadLocal.get() == null) {
                    threadLocal.set(new StringBuilder());
                }
                StringBuilder sb = (StringBuilder) threadLocal.get();
                sb.setLength(0);
                while (i6 < i7) {
                    sb.append(charSequence.charAt(i6));
                    i6++;
                }
                TextPaint textPaint = lVar.f5975a;
                String sb2 = sb.toString();
                ThreadLocal threadLocal2 = H.c.f1415a;
                if (Build.VERSION.SDK_INT >= 23) {
                    z5 = D.c.h(textPaint, sb2);
                } else {
                    int length = sb2.length();
                    if (length != 1 || !Character.isWhitespace(sb2.charAt(0))) {
                        float measureText = textPaint.measureText("\udfffd");
                        float measureText2 = textPaint.measureText("m");
                        float measureText3 = textPaint.measureText(sb2);
                        float f6 = 0.0f;
                        if (measureText3 != 0.0f) {
                            if (sb2.codePointCount(0, sb2.length()) > 1) {
                                if (measureText3 <= measureText2 * 2.0f) {
                                    int i10 = 0;
                                    while (i10 < length) {
                                        int charCount = Character.charCount(sb2.codePointAt(i10)) + i10;
                                        f6 += textPaint.measureText(sb2, i10, charCount);
                                        i10 = charCount;
                                    }
                                }
                            }
                            if (measureText3 == measureText) {
                                ThreadLocal threadLocal3 = H.c.f1415a;
                                N.a aVar = (N.a) threadLocal3.get();
                                if (aVar == null) {
                                    aVar = new N.a(new Rect(), new Rect());
                                    threadLocal3.set(aVar);
                                } else {
                                    ((Rect) aVar.f2164a).setEmpty();
                                    ((Rect) aVar.f2165b).setEmpty();
                                }
                                Rect rect = (Rect) aVar.f2164a;
                                textPaint.getTextBounds("\udfffd", 0, 2, rect);
                                Object obj = aVar.f2165b;
                                textPaint.getTextBounds(sb2, 0, length, (Rect) obj);
                                z5 = !rect.equals(obj);
                            }
                        }
                    }
                    z5 = true;
                }
                if (!z5) {
                    i8 = 2;
                } else {
                    i8 = 1;
                }
                kVar.f5973c = i8;
            }
            z5 = false;
            if (!z5) {
            }
            kVar.f5973c = i8;
        }
        if (kVar.f5973c == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int V(int i6) {
        int i7;
        int[] iArr = (int[]) this.f22687l;
        if (iArr == null || i6 >= iArr.length) {
            return -1;
        }
        if (((ArrayList) this.f22688m) != null) {
            k0 S5 = S(i6);
            if (S5 != null) {
                ((ArrayList) this.f22688m).remove(S5);
            }
            int size = ((ArrayList) this.f22688m).size();
            int i8 = 0;
            while (true) {
                if (i8 < size) {
                    if (((k0) ((ArrayList) this.f22688m).get(i8)).f23770k >= i6) {
                        break;
                    }
                    i8++;
                } else {
                    i8 = -1;
                    break;
                }
            }
            if (i8 != -1) {
                k0 k0Var = (k0) ((ArrayList) this.f22688m).get(i8);
                ((ArrayList) this.f22688m).remove(i8);
                i7 = k0Var.f23770k;
                if (i7 != -1) {
                    int[] iArr2 = (int[]) this.f22687l;
                    Arrays.fill(iArr2, i6, iArr2.length, -1);
                    return ((int[]) this.f22687l).length;
                }
                int min = Math.min(i7 + 1, ((int[]) this.f22687l).length);
                Arrays.fill((int[]) this.f22687l, i6, min, -1);
                return min;
            }
        }
        i7 = -1;
        if (i7 != -1) {
        }
    }

    public void W(int i6, int i7) {
        int[] iArr = (int[]) this.f22687l;
        if (iArr != null && i6 < iArr.length) {
            int i8 = i6 + i7;
            O(i8);
            int[] iArr2 = (int[]) this.f22687l;
            System.arraycopy(iArr2, i6, iArr2, i8, (iArr2.length - i6) - i7);
            Arrays.fill((int[]) this.f22687l, i6, i8, -1);
            ArrayList arrayList = (ArrayList) this.f22688m;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    k0 k0Var = (k0) ((ArrayList) this.f22688m).get(size);
                    int i9 = k0Var.f23770k;
                    if (i9 >= i6) {
                        k0Var.f23770k = i9 + i7;
                    }
                }
            }
        }
    }

    public void X(int i6, int i7) {
        int[] iArr = (int[]) this.f22687l;
        if (iArr != null && i6 < iArr.length) {
            int i8 = i6 + i7;
            O(i8);
            int[] iArr2 = (int[]) this.f22687l;
            System.arraycopy(iArr2, i8, iArr2, i6, (iArr2.length - i6) - i7);
            int[] iArr3 = (int[]) this.f22687l;
            Arrays.fill(iArr3, iArr3.length - i7, iArr3.length, -1);
            ArrayList arrayList = (ArrayList) this.f22688m;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    k0 k0Var = (k0) ((ArrayList) this.f22688m).get(size);
                    int i9 = k0Var.f23770k;
                    if (i9 >= i6) {
                        if (i9 < i8) {
                            ((ArrayList) this.f22688m).remove(size);
                        } else {
                            k0Var.f23770k = i9 - i7;
                        }
                    }
                }
            }
        }
    }

    public void Y(G g) {
        C1816u c1816u = (C1816u) this.f22688m;
        try {
            try {
                ((InterfaceC1802f) this.f22687l).k(c1816u, c1816u.d(g));
            } catch (Throwable th) {
                U.o(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            U.o(th2);
            o(th2);
        }
    }

    public C0083p Z(e0 e0Var, int i6) {
        n0 n0Var;
        C0083p c0083p;
        C2044j c2044j = (C2044j) this.f22687l;
        int d6 = c2044j.d(e0Var);
        if (d6 >= 0 && (n0Var = (n0) c2044j.j(d6)) != null) {
            int i7 = n0Var.f23789a;
            if ((i7 & i6) != 0) {
                int i8 = i7 & (~i6);
                n0Var.f23789a = i8;
                if (i6 == 4) {
                    c0083p = n0Var.f23790b;
                } else if (i6 == 8) {
                    c0083p = n0Var.f23791c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i8 & 12) == 0) {
                    c2044j.h(d6);
                    n0Var.f23789a = 0;
                    n0Var.f23790b = null;
                    n0Var.f23791c = null;
                    n0.f23788d.c(n0Var);
                }
                return c0083p;
            }
        }
        return null;
    }

    @Override // f4.b
    public void a(Object obj) {
        boolean[] zArr;
        boolean[] zArr2;
        int i6;
        C1616t c1616t = (C1616t) obj;
        CalendarWidget calendarWidget = (CalendarWidget) this.f22688m;
        if (!calendarWidget.isAttachedToWindow()) {
            return;
        }
        calendarWidget.f18579p1 = c1616t.f18961b;
        ArrayList arrayList = c1616t.f18962c;
        if (arrayList == null) {
            arrayList = new ArrayList(0);
        }
        calendarWidget.f18580q1 = arrayList;
        if (calendarWidget.f18579p1.isEmpty()) {
            calendarWidget.f18579p1.add(new C3.a(0, -16711936, calendarWidget.f18568b1.getString(R.string.no_more_events), ""));
        }
        C3.d dVar = calendarWidget.j1;
        if (dVar != null) {
            dVar.f750q = calendarWidget.f18579p1;
            dVar.f();
        }
        C3.d dVar2 = calendarWidget.f18575k1;
        if (dVar2 != null) {
            dVar2.f750q = calendarWidget.f18580q1;
            dVar2.f();
        }
        AppCompatImageView appCompatImageView = calendarWidget.f18572f1;
        if (appCompatImageView != null) {
            if (c1616t.f18960a > 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            appCompatImageView.setVisibility(i6);
        }
        if (calendarWidget.f18578o1 != null && (zArr = calendarWidget.f18581r1) != null && (zArr2 = c1616t.g) != null) {
            System.arraycopy(zArr2, 0, zArr, 0, zArr.length);
            calendarWidget.f18578o1.b(c1616t.f18963d, c1616t.e, c1616t.f18964f, calendarWidget.f18581r1, (Locale) this.f22687l);
        }
        calendarWidget.f18583t1 = true;
    }

    public void a0(Class cls, Class cls2, Class cls3, List list) {
        synchronized (((C2039e) this.f22688m)) {
            ((C2039e) this.f22688m).put(new s1.k(cls, cls2, cls3), list);
        }
    }

    public void b(Object obj, String str) {
        ((ArrayList) this.f22687l).add(Up.o(str, "=", String.valueOf(obj)));
    }

    public void b0(e0 e0Var) {
        n0 n0Var = (n0) ((C2044j) this.f22687l).get(e0Var);
        if (n0Var == null) {
            return;
        }
        n0Var.f23789a &= -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        ((CalendarWidget) this.f22688m).f18565G1 = (AtomicReference) interfaceC1795b;
    }

    public void c0(e0 e0Var) {
        C2042h c2042h = (C2042h) this.f22688m;
        int k5 = c2042h.k() - 1;
        while (true) {
            if (k5 < 0) {
                break;
            }
            if (e0Var == c2042h.m(k5)) {
                Object[] objArr = c2042h.f23569m;
                Object obj = objArr[k5];
                Object obj2 = AbstractC2043i.f23571a;
                if (obj != obj2) {
                    objArr[k5] = obj2;
                    c2042h.f23567k = true;
                }
            } else {
                k5--;
            }
        }
        n0 n0Var = (n0) ((C2044j) this.f22687l).remove(e0Var);
        if (n0Var != null) {
            n0Var.f23789a = 0;
            n0Var.f23790b = null;
            n0Var.f23791c = null;
            n0.f23788d.c(n0Var);
        }
    }

    public void d0(int i6, Bundle bundle, Messenger messenger) {
        Message obtain = Message.obtain();
        obtain.what = i6;
        obtain.arg1 = 1;
        obtain.setData(bundle);
        obtain.replyTo = messenger;
        ((Messenger) this.f22687l).send(obtain);
    }

    @Override // X0.b
    public boolean e(Object obj, File file, X0.i iVar) {
        return ((C1753b) this.f22688m).e(new C1755d((InterfaceC0151a) this.f22687l, ((BitmapDrawable) ((z) obj).get()).getBitmap()), file, iVar);
    }

    public void e0(com.bumptech.glide.e eVar) {
        boolean z5;
        androidx.lifecycle.x xVar = (androidx.lifecycle.x) this.f22687l;
        synchronized (xVar.f6304a) {
            if (xVar.f6308f == androidx.lifecycle.x.f6303k) {
                z5 = true;
            } else {
                z5 = false;
            }
            xVar.f6308f = eVar;
        }
        if (z5) {
            C1966b.o0().p0(xVar.f6311j);
        }
        if (eVar instanceof r) {
            ((S0.k) this.f22688m).j((r) eVar);
        } else if (eVar instanceof p) {
            ((S0.k) this.f22688m).k(((p) eVar).e);
        }
    }

    @Override // com.google.android.gms.internal.ads.J3
    public void f(K3 k32) {
        E1.k.h("Failed to load URL: " + ((String) this.f22687l) + "\n" + k32.toString());
        ((com.google.android.gms.ads.internal.util.r) this.f22688m).b(null);
    }

    public void f0(boolean z5, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.f22687l)) {
            hashMap = new HashMap((Map) this.f22687l);
        }
        synchronized (((Map) this.f22688m)) {
            hashMap2 = new HashMap((Map) this.f22688m);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z5 || ((Boolean) entry.getValue()).booleanValue()) {
                entry.getKey().getClass();
                throw new ClassCastException();
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z5 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((r2.g) entry2.getKey()).c(new U1.d(status));
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void g(Exception exc) {
        C c6 = (C) this.f22688m;
        d1.r rVar = (d1.r) this.f22687l;
        d1.r rVar2 = c6.f4189p;
        if (rVar2 != null && rVar2 == rVar) {
            C c7 = (C) this.f22688m;
            d1.r rVar3 = (d1.r) this.f22687l;
            Z0.i iVar = c7.f4185l;
            Z0.d dVar = c7.f4190q;
            com.bumptech.glide.load.data.e eVar = rVar3.f21086c;
            iVar.c(dVar, exc, eVar, eVar.c());
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void h(Object obj) {
        C c6 = (C) this.f22688m;
        d1.r rVar = (d1.r) this.f22687l;
        d1.r rVar2 = c6.f4189p;
        if (rVar2 != null && rVar2 == rVar) {
            C c7 = (C) this.f22688m;
            d1.r rVar3 = (d1.r) this.f22687l;
            Z0.k kVar = c7.f4184k.f4218p;
            if (obj != null && kVar.a(rVar3.f21086c.c())) {
                c7.f4188o = obj;
                c7.f4185l.n(2);
            } else {
                Z0.i iVar = c7.f4185l;
                X0.f fVar = rVar3.f21084a;
                com.bumptech.glide.load.data.e eVar = rVar3.f21086c;
                iVar.a(fVar, obj, eVar, eVar.c(), c7.f4190q);
            }
        }
    }

    public void h0(InterfaceC0045u0 interfaceC0045u0) {
        synchronized (this.f22687l) {
            this.f22688m = interfaceC0045u0;
        }
    }

    @Override // m3.q
    public View i() {
        return ((com.luutinhit.launcher6.appslibrary.n) this.f22688m).f17741r;
    }

    @Override // h5.InterfaceC1806j
    public Object j(Object obj) {
        J j6 = (J) obj;
        I i6 = j6.f3358k;
        if (i6 == null) {
            d5.h g = j6.g();
            t c6 = j6.c();
            Charset charset = StandardCharsets.UTF_8;
            if (c6 != null) {
                try {
                    String str = c6.f3463c;
                    if (str != null) {
                        charset = Charset.forName(str);
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
            i6 = new I(g, charset);
            j6.f3358k = i6;
        }
        ((D1.m) this.f22687l).getClass();
        C1732a c1732a = new C1732a(i6);
        c1732a.f21299l = false;
        try {
            Object a6 = ((X2.j) this.f22688m).a(c1732a);
            if (c1732a.N() == 10) {
                return a6;
            }
            throw new C0104l("JSON document was not fully consumed.", 2);
        } finally {
            j6.close();
        }
    }

    public void k(k0 k0Var) {
        if (((ArrayList) this.f22688m) == null) {
            this.f22688m = new ArrayList();
        }
        int size = ((ArrayList) this.f22688m).size();
        for (int i6 = 0; i6 < size; i6++) {
            k0 k0Var2 = (k0) ((ArrayList) this.f22688m).get(i6);
            if (k0Var2.f23770k == k0Var.f23770k) {
                ((ArrayList) this.f22688m).remove(i6);
            }
            if (k0Var2.f23770k >= k0Var.f23770k) {
                ((ArrayList) this.f22688m).add(i6, k0Var);
                return;
            }
        }
        ((ArrayList) this.f22688m).add(k0Var);
    }

    @Override // X0.l
    public int l(X0.i iVar) {
        return 2;
    }

    public void m(e0 e0Var, C0083p c0083p) {
        C2044j c2044j = (C2044j) this.f22687l;
        n0 n0Var = (n0) c2044j.get(e0Var);
        if (n0Var == null) {
            n0Var = n0.a();
            c2044j.put(e0Var, n0Var);
        }
        n0Var.f23791c = c0083p;
        n0Var.f23789a |= 8;
    }

    public String n(X0.f fVar) {
        String str;
        C0220g c0220g = (C0220g) ((C2123b) this.f22688m).a();
        try {
            fVar.a(c0220g.f6687k);
            byte[] digest = c0220g.f6687k.digest();
            char[] cArr = s1.m.f23995b;
            synchronized (cArr) {
                for (int i6 = 0; i6 < digest.length; i6++) {
                    byte b2 = digest[i6];
                    int i7 = i6 * 2;
                    char[] cArr2 = s1.m.f23994a;
                    cArr[i7] = cArr2[(b2 & 255) >>> 4];
                    cArr[i7 + 1] = cArr2[b2 & 15];
                }
                str = new String(cArr);
            }
            return str;
        } finally {
            ((C2123b) this.f22688m).c(c0220g);
        }
    }

    public void o(Throwable th) {
        try {
            ((InterfaceC1802f) this.f22687l).z((C1816u) this.f22688m, th);
        } catch (Throwable th2) {
            U.o(th2);
            th2.printStackTrace();
        }
    }

    @Override // f4.b
    public void onError(Throwable th) {
        th.getMessage();
    }

    public void p() {
        int[] iArr = (int[]) this.f22687l;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f22688m = null;
    }

    @Override // m3.q
    public Bitmap r() {
        return ((com.luutinhit.launcher6.appslibrary.n) this.f22688m).Z();
    }

    @Override // h5.InterfaceC1801e
    public Type s() {
        return (Type) this.f22687l;
    }

    @Override // m3.q
    public float t() {
        return ((com.luutinhit.launcher6.appslibrary.n) this.f22688m).f17725H;
    }

    public String toString() {
        int lastIndexOf;
        switch (this.f22686k) {
            case 12:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f22688m.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f22687l;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    sb.append((String) arrayList.get(i6));
                    if (i6 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case C0898l7.zzm /* 21 */:
                StringBuilder sb2 = new StringBuilder(128);
                sb2.append("LoaderManager{");
                sb2.append(Integer.toHexString(System.identityHashCode(this)));
                sb2.append(" in ");
                Object obj = this.f22687l;
                String simpleName = obj.getClass().getSimpleName();
                if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
                    simpleName = simpleName.substring(lastIndexOf + 1);
                }
                sb2.append(simpleName);
                sb2.append('{');
                sb2.append(Integer.toHexString(System.identityHashCode(obj)));
                sb2.append("}}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.u(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void v(boolean z5) {
        B b2 = (B) this.f22688m;
        FragmentActivity fragmentActivity = b2.f6019n.f6214l;
        androidx.fragment.app.o oVar = b2.f6021p;
        if (oVar != null) {
            oVar.o().f6016k.v(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void w(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.w(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void x(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.x(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // m3.q
    public RenderNode y() {
        return ((BlurSourceFrameLayout) this.f22687l).getContentNode();
    }

    public void z(boolean z5) {
        androidx.fragment.app.o oVar = ((B) this.f22688m).f6021p;
        if (oVar != null) {
            oVar.o().f6016k.z(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f22687l).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z5) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public /* synthetic */ h(int i6, boolean z5) {
        this.f22686k = i6;
    }

    public /* synthetic */ h(Object obj, Object obj2, int i6, boolean z5) {
        this.f22686k = i6;
        this.f22687l = obj;
        this.f22688m = obj2;
    }

    public /* synthetic */ h(Object obj) {
        this.f22686k = 12;
        this.f22688m = obj;
        this.f22687l = new ArrayList();
    }

    public h(String str, android.support.v4.media.session.i iVar, P2.e eVar) {
        this.f22686k = 9;
        this.f22688m = str;
        this.f22687l = iVar;
    }

    public h(WorkDatabase_Impl workDatabase_Impl, int i6) {
        this.f22686k = i6;
        switch (i6) {
            case 7:
                this.f22687l = workDatabase_Impl;
                this.f22688m = new Q0.b(workDatabase_Impl, 3);
                return;
            default:
                this.f22687l = workDatabase_Impl;
                this.f22688m = new Q0.b(workDatabase_Impl, 0);
                return;
        }
    }

    public h(int i6) {
        this.f22686k = i6;
        switch (i6) {
            case 10:
                this.f22687l = Collections.synchronizedMap(new WeakHashMap());
                this.f22688m = Collections.synchronizedMap(new WeakHashMap());
                return;
            case 17:
                this.f22687l = new x(2, 1000L);
                this.f22688m = AbstractC2125d.a(10, new P2.e(28));
                return;
            case 26:
                this.f22687l = new AtomicReference();
                this.f22688m = new C2044j(0);
                return;
            case 28:
                this.f22687l = new C2044j(0);
                this.f22688m = new C2042h();
                return;
            case 29:
                this.f22687l = new Object();
                return;
            default:
                this.f22687l = new androidx.lifecycle.x();
                this.f22688m = new Object();
                e0(s.f1777d);
                return;
        }
    }

    @Override // f4.b
    public void d() {
    }

    public h(androidx.lifecycle.r rVar, M m5) {
        C1726a c1726a;
        this.f22686k = 21;
        this.f22687l = rVar;
        I4.d.e(m5, "store");
        C1698a c1698a = C1698a.f21040l;
        I4.d.e(c1698a, "defaultCreationExtras");
        String canonicalName = C1726a.class.getCanonicalName();
        if (canonicalName != null) {
            String concat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            I4.d.e(concat, "key");
            LinkedHashMap linkedHashMap = m5.f6268a;
            K k5 = (K) linkedHashMap.get(concat);
            if (C1726a.class.isInstance(k5)) {
                I4.d.c(k5, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            } else {
                C1699b c1699b = new C1699b(c1698a);
                ((LinkedHashMap) c1699b.f811k).put(L.f6266b, concat);
                try {
                    c1726a = new C1726a();
                } catch (AbstractMethodError unused) {
                    c1726a = new C1726a();
                }
                k5 = c1726a;
                K k6 = (K) linkedHashMap.put(concat, k5);
                if (k6 != null) {
                    k6.a();
                }
            }
            this.f22688m = (C1726a) k5;
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public h(B b2) {
        this.f22686k = 16;
        this.f22687l = new CopyOnWriteArrayList();
        this.f22688m = b2;
    }

    public h(Runnable runnable) {
        this.f22686k = 5;
        this.f22688m = new CopyOnWriteArrayList();
        new HashMap();
        this.f22687l = runnable;
    }

    public h(C1956d c1956d, P2.e eVar, androidx.emoji2.text.l lVar) {
        this.f22686k = 15;
        this.f22687l = c1956d;
        this.f22688m = lVar;
    }

    public h(ArrayList arrayList, ArrayList arrayList2) {
        this.f22686k = 3;
        int size = arrayList.size();
        this.f22687l = new int[size];
        this.f22688m = new float[size];
        for (int i6 = 0; i6 < size; i6++) {
            ((int[]) this.f22687l)[i6] = ((Integer) arrayList.get(i6)).intValue();
            ((float[]) this.f22688m)[i6] = ((Float) arrayList2.get(i6)).floatValue();
        }
    }

    public h(int i6, int i7) {
        this.f22686k = 3;
        this.f22687l = new int[]{i6, i7};
        this.f22688m = new float[]{0.0f, 1.0f};
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.text.Editable$Factory, Z.a] */
    public h(EditText editText) {
        this.f22686k = 1;
        this.f22687l = editText;
        Z.i iVar = new Z.i(editText);
        this.f22688m = iVar;
        editText.addTextChangedListener(iVar);
        if (Z.a.f4150b == null) {
            synchronized (Z.a.f4149a) {
                try {
                    if (Z.a.f4150b == null) {
                        ?? factory = new Editable.Factory();
                        try {
                            Z.a.f4151c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, Z.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        Z.a.f4150b = factory;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(Z.a.f4150b);
    }

    public h(int i6, int i7, int i8) {
        this.f22686k = 3;
        this.f22687l = new int[]{i6, i7, i8};
        this.f22688m = new float[]{0.0f, 0.5f, 1.0f};
    }
}
