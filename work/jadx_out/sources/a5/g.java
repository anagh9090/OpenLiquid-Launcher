package a5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class g implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4700a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4701b;

    /* renamed from: c, reason: collision with root package name */
    public String f4702c;

    public g(ArrayList arrayList) {
        this.f4700a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = U4.b.f3587b;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.f4701b = true;
            return null;
        }
        boolean equals = name.equals("protocols");
        ArrayList arrayList = this.f4700a;
        if (equals && objArr.length == 0) {
            return arrayList;
        }
        if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list = (List) obj2;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    String str = (String) list.get(i6);
                    if (arrayList.contains(str)) {
                        this.f4702c = str;
                        return str;
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f4702c = str2;
                return str2;
            }
        }
        if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
            this.f4702c = (String) objArr[0];
            return null;
        }
        return method.invoke(this, objArr);
    }
}
