package com.raizlabs.android.dbflow.runtime;

import com.raizlabs.android.dbflow.structure.BaseModel;
import com.raizlabs.android.dbflow.structure.ModelAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DirectModelNotifier implements ModelNotifier {
    private static DirectModelNotifier notifier;
    private final Map<Class<?>, Set<OnModelStateChangedListener>> modelChangedListenerMap = new LinkedHashMap();
    private final Map<Class<?>, Set<OnTableChangedListener>> tableChangedListenerMap = new LinkedHashMap();
    private final TableNotifierRegister singleRegister = new DirectTableNotifierRegister();

    private class DirectTableNotifierRegister implements TableNotifierRegister {
        private final OnTableChangedListener internalChangeListener;
        private OnTableChangedListener modelChangedListener;
        private List<Class> registeredTables;

        private DirectTableNotifierRegister() {
            this.registeredTables = new ArrayList();
            this.internalChangeListener = new OnTableChangedListener() { // from class: com.raizlabs.android.dbflow.runtime.DirectModelNotifier.DirectTableNotifierRegister.1
                @Override // com.raizlabs.android.dbflow.runtime.OnTableChangedListener
                public void onTableChanged(Class<?> cls, BaseModel.Action action) {
                    if (DirectTableNotifierRegister.this.modelChangedListener != null) {
                        DirectTableNotifierRegister.this.modelChangedListener.onTableChanged(cls, action);
                    }
                }
            };
        }

        @Override // com.raizlabs.android.dbflow.runtime.TableNotifierRegister
        public boolean isSubscribed() {
            return !this.registeredTables.isEmpty();
        }

        @Override // com.raizlabs.android.dbflow.runtime.TableNotifierRegister
        public <T> void register(Class<T> cls) {
            this.registeredTables.add(cls);
            DirectModelNotifier.this.registerForTableChanges(cls, this.internalChangeListener);
        }

        @Override // com.raizlabs.android.dbflow.runtime.TableNotifierRegister
        public void setListener(OnTableChangedListener onTableChangedListener) {
            this.modelChangedListener = onTableChangedListener;
        }

        @Override // com.raizlabs.android.dbflow.runtime.TableNotifierRegister
        public <T> void unregister(Class<T> cls) {
            this.registeredTables.remove(cls);
            DirectModelNotifier.this.unregisterForTableChanges(cls, this.internalChangeListener);
        }

        @Override // com.raizlabs.android.dbflow.runtime.TableNotifierRegister
        public void unregisterAll() {
            Iterator<Class> it = this.registeredTables.iterator();
            while (it.hasNext()) {
                DirectModelNotifier.this.unregisterForTableChanges(it.next(), this.internalChangeListener);
            }
            this.modelChangedListener = null;
        }
    }

    public interface ModelChangedListener<T> extends OnModelStateChangedListener<T>, OnTableChangedListener {
    }

    public interface OnModelStateChangedListener<T> {
        void onModelChanged(T t, BaseModel.Action action);
    }

    public static DirectModelNotifier get() {
        if (notifier == null) {
            notifier = new DirectModelNotifier();
        }
        return notifier;
    }

    @Override // com.raizlabs.android.dbflow.runtime.ModelNotifier
    public TableNotifierRegister newRegister() {
        return this.singleRegister;
    }

    @Override // com.raizlabs.android.dbflow.runtime.ModelNotifier
    public <T> void notifyModelChanged(T t, ModelAdapter<T> modelAdapter, BaseModel.Action action) {
        Set<OnModelStateChangedListener> set = this.modelChangedListenerMap.get(modelAdapter.getModelClass());
        if (set != null) {
            for (OnModelStateChangedListener onModelStateChangedListener : set) {
                if (onModelStateChangedListener != null) {
                    onModelStateChangedListener.onModelChanged(t, action);
                }
            }
        }
    }

    @Override // com.raizlabs.android.dbflow.runtime.ModelNotifier
    public <T> void notifyTableChanged(Class<T> cls, BaseModel.Action action) {
        Set<OnTableChangedListener> set = this.tableChangedListenerMap.get(cls);
        if (set != null) {
            for (OnTableChangedListener onTableChangedListener : set) {
                if (onTableChangedListener != null) {
                    onTableChangedListener.onTableChanged(cls, action);
                }
            }
        }
    }

    public <T> void registerForModelStateChanges(Class<T> cls, OnModelStateChangedListener<T> onModelStateChangedListener) {
        Set<OnModelStateChangedListener> linkedHashSet = this.modelChangedListenerMap.get(cls);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.modelChangedListenerMap.put(cls, linkedHashSet);
        }
        linkedHashSet.add(onModelStateChangedListener);
    }

    public <T> void registerForTableChanges(Class<T> cls, OnTableChangedListener onTableChangedListener) {
        Set<OnTableChangedListener> linkedHashSet = this.tableChangedListenerMap.get(cls);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.tableChangedListenerMap.put(cls, linkedHashSet);
        }
        linkedHashSet.add(onTableChangedListener);
    }

    public <T> void unregisterForModelStateChanges(Class<T> cls, OnModelStateChangedListener<T> onModelStateChangedListener) {
        Set<OnModelStateChangedListener> set = this.modelChangedListenerMap.get(cls);
        if (set != null) {
            set.remove(onModelStateChangedListener);
        }
    }

    public <T> void unregisterForTableChanges(Class<T> cls, OnTableChangedListener onTableChangedListener) {
        Set<OnTableChangedListener> set = this.tableChangedListenerMap.get(cls);
        if (set != null) {
            set.remove(onTableChangedListener);
        }
    }

    private DirectModelNotifier() {
        if (notifier == null) {
        } else {
            throw new IllegalStateException("Cannot instantiate more than one DirectNotifier. Use DirectNotifier.get()");
        }
    }

    public <T> void registerForModelChanges(Class<T> cls, ModelChangedListener<T> modelChangedListener) {
        registerForModelStateChanges(cls, modelChangedListener);
        registerForTableChanges(cls, modelChangedListener);
    }

    public <T> void unregisterForModelChanges(Class<T> cls, ModelChangedListener<T> modelChangedListener) {
        unregisterForModelStateChanges(cls, modelChangedListener);
        unregisterForTableChanges(cls, modelChangedListener);
    }
}
