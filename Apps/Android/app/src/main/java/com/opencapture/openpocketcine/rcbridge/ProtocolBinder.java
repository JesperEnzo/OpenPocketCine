package com.opencapture.openpocketcine.rcbridge;

import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;

/**
 * 跨进程 {@code IPackListener} 的 binder 承载。
 *
 * <p>Kotlin 匿名继承 {@link Binder} 重写 protected {@code onTransact} 在本工程编译期解析不通
 * （NOTHING_TO_OVERRIDE），这里用 Java 子类承载该事务，解析出的 parcel 回调交回 Kotlin 侧。
 * 事务 1 = onSuccess(Pack)，2 = onFailure(ECode)。
 */
public class ProtocolBinder extends Binder {

    public interface OnTransact {
        void onSuccess(Parcel data, boolean present);
        void onFailure();
    }

    private static final String DESCRIPTOR = "com.dji.protocol.IPackListener";
    private static final int TX_ON_SUCCESS = 1;
    private static final int TX_ON_FAILURE = 2;

    private final OnTransact callback;

    public ProtocolBinder(OnTransact callback) {
        this.callback = callback;
    }

    @Override
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
        if (code == TX_ON_SUCCESS) {
            data.enforceInterface(DESCRIPTOR);
            boolean present = data.readInt() != 0;
            callback.onSuccess(data, present);
            return true;
        }
        if (code == TX_ON_FAILURE) {
            data.enforceInterface(DESCRIPTOR);
            callback.onFailure();
            return true;
        }
        return super.onTransact(code, data, reply, flags);
    }
}
