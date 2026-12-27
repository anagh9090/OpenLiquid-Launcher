package androidx.fragment.app;

import androidx.lifecycle.EnumC0210m;
import com.google.android.renderscript.R;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0184a implements z {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6094a;

    /* renamed from: b, reason: collision with root package name */
    public int f6095b;

    /* renamed from: c, reason: collision with root package name */
    public int f6096c;

    /* renamed from: d, reason: collision with root package name */
    public int f6097d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f6098f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public String f6099h;

    /* renamed from: i, reason: collision with root package name */
    public int f6100i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f6101j;

    /* renamed from: k, reason: collision with root package name */
    public int f6102k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f6103l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f6104m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f6105n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6106o;

    /* renamed from: p, reason: collision with root package name */
    public final B f6107p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6108q;

    /* renamed from: r, reason: collision with root package name */
    public int f6109r;

    public C0184a(B b2) {
        b2.y();
        p pVar = b2.f6019n;
        if (pVar != null) {
            pVar.f6214l.getClassLoader();
        }
        this.f6094a = new ArrayList();
        this.f6106o = false;
        this.f6109r = -1;
        this.f6107p = b2;
    }

    @Override // androidx.fragment.app.z
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (B.A(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.g) {
            B b2 = this.f6107p;
            if (b2.f6011d == null) {
                b2.f6011d = new ArrayList();
            }
            b2.f6011d.add(this);
            return true;
        }
        return true;
    }

    public final void b(I i6) {
        this.f6094a.add(i6);
        i6.f6077c = this.f6095b;
        i6.f6078d = this.f6096c;
        i6.e = this.f6097d;
        i6.f6079f = this.e;
    }

    public final void c(int i6) {
        if (this.g) {
            if (B.A(2)) {
                toString();
            }
            ArrayList arrayList = this.f6094a;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                I i8 = (I) arrayList.get(i7);
                o oVar = i8.f6076b;
                if (oVar != null) {
                    oVar.f6171B += i6;
                    if (B.A(2)) {
                        Objects.toString(i8.f6076b);
                        int i9 = i8.f6076b.f6171B;
                    }
                }
            }
        }
    }

    public final int d(boolean z5) {
        if (!this.f6108q) {
            if (B.A(2)) {
                toString();
                PrintWriter printWriter = new PrintWriter(new K());
                f("  ", printWriter, true);
                printWriter.close();
            }
            this.f6108q = true;
            boolean z6 = this.g;
            B b2 = this.f6107p;
            if (z6) {
                this.f6109r = b2.f6014i.getAndIncrement();
            } else {
                this.f6109r = -1;
            }
            b2.r(this, z5);
            return this.f6109r;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void e(int i6, o oVar, String str, int i7) {
        Class<?> cls = oVar.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str2 = oVar.f6178I;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("Can't change tag of fragment " + oVar + ": was " + oVar.f6178I + " now " + str);
                }
                oVar.f6178I = str;
            }
            if (i6 != 0) {
                if (i6 != -1) {
                    int i8 = oVar.f6176G;
                    if (i8 != 0 && i8 != i6) {
                        throw new IllegalStateException("Can't change container ID of fragment " + oVar + ": was " + oVar.f6176G + " now " + i6);
                    }
                    oVar.f6176G = i6;
                    oVar.f6177H = i6;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + oVar + " with tag " + str + " to container view with no id");
                }
            }
            b(new I(i7, oVar));
            oVar.f6172C = this.f6107p;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void f(String str, PrintWriter printWriter, boolean z5) {
        String str2;
        if (z5) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f6099h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f6109r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f6108q);
            if (this.f6098f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f6098f));
            }
            if (this.f6095b != 0 || this.f6096c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6095b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f6096c));
            }
            if (this.f6097d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f6097d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.f6100i != 0 || this.f6101j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6100i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f6101j);
            }
            if (this.f6102k != 0 || this.f6103l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f6102k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f6103l);
            }
        }
        ArrayList arrayList = this.f6094a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                I i7 = (I) arrayList.get(i6);
                switch (i7.f6075a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + i7.f6075a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(i7.f6076b);
                if (z5) {
                    if (i7.f6077c != 0 || i7.f6078d != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(i7.f6077c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(i7.f6078d));
                    }
                    if (i7.e != 0 || i7.f6079f != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(i7.e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(i7.f6079f));
                    }
                }
            }
        }
    }

    public final void g(o oVar) {
        e(R.id.container, oVar, null, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, androidx.fragment.app.I] */
    public final void h(o oVar, EnumC0210m enumC0210m) {
        B b2 = oVar.f6172C;
        B b6 = this.f6107p;
        if (b2 == b6) {
            if (enumC0210m == EnumC0210m.f6283l && oVar.f6197k > -1) {
                throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + enumC0210m + " after the Fragment has been created");
            }
            if (enumC0210m != EnumC0210m.f6282k) {
                ?? obj = new Object();
                obj.f6075a = 10;
                obj.f6076b = oVar;
                obj.g = oVar.f6191V;
                obj.f6080h = enumC0210m;
                b(obj);
                return;
            }
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + enumC0210m + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + b6);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f6109r >= 0) {
            sb.append(" #");
            sb.append(this.f6109r);
        }
        if (this.f6099h != null) {
            sb.append(" ");
            sb.append(this.f6099h);
        }
        sb.append("}");
        return sb.toString();
    }
}
