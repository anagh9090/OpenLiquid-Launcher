package Z0;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class u extends Exception {

    /* renamed from: p, reason: collision with root package name */
    public static final StackTraceElement[] f4316p = new StackTraceElement[0];

    /* renamed from: k, reason: collision with root package name */
    public final List f4317k;

    /* renamed from: l, reason: collision with root package name */
    public X0.f f4318l;

    /* renamed from: m, reason: collision with root package name */
    public int f4319m;

    /* renamed from: n, reason: collision with root package name */
    public Class f4320n;

    /* renamed from: o, reason: collision with root package name */
    public final String f4321o;

    public u(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (th instanceof u) {
            Iterator it = ((u) th).f4317k.iterator();
            while (it.hasNext()) {
                a((Throwable) it.next(), arrayList);
            }
            return;
        }
        arrayList.add(th);
    }

    public static void b(List list, t tVar) {
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            tVar.append("Cause (");
            int i7 = i6 + 1;
            tVar.append(String.valueOf(i7));
            tVar.append(" of ");
            tVar.append(String.valueOf(size));
            tVar.append("): ");
            Throwable th = (Throwable) list.get(i6);
            if (th instanceof u) {
                ((u) th).d(tVar);
            } else {
                c(th, tVar);
            }
            i6 = i7;
        }
    }

    public static void c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void d(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.f4317k, new t(appendable));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f4321o);
        String str4 = "";
        if (this.f4320n == null) {
            str = "";
        } else {
            str = ", " + this.f4320n;
        }
        sb.append(str);
        int i6 = this.f4319m;
        if (i6 == 0) {
            str2 = "";
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                str3 = "null";
                            } else {
                                str3 = "MEMORY_CACHE";
                            }
                        } else {
                            str3 = "RESOURCE_DISK_CACHE";
                        }
                    } else {
                        str3 = "DATA_DISK_CACHE";
                    }
                } else {
                    str3 = "REMOTE";
                }
            } else {
                str3 = "LOCAL";
            }
            str2 = ", ".concat(str3);
        }
        sb.append(str2);
        if (this.f4318l != null) {
            str4 = ", " + this.f4318l;
        }
        sb.append(str4);
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            Throwable th = (Throwable) obj;
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        d(System.err);
    }

    public u(String str, List list) {
        this.f4321o = str;
        setStackTrace(f4316p);
        this.f4317k = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        d(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        d(printWriter);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
