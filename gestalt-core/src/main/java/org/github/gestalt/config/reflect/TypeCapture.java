package org.github.gestalt.config.reflect;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * a java doesn't have reified generics so if we are trying to get the type of a list at runtime
 * we are unable to.
 * This class is modeled on the TypeToken from Guava, TypeLiteral from guice and jackson.
 *
 * @param <T> type to capture
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public class TypeCapture<T> {

    /**
     * Raw type for this TypeCapture.
     */
    protected final Class<?> rawType;

    /**
     * type for this TypeCapture.
     */
    protected final Type type;

    /**
     * hashcode for this TypeCapture.
     */
    protected final int hashCode;

    /**
     * The default constructor is used in the form new TypeCapture&#60;List&#60;String&#62;&#62;() { };
     * This will capture the type of List&#60;string&#62; and save it, allowing us to know at runtime the type of a list.
     */
    protected TypeCapture() {
        this.type = getSuperclassTypeParameter(getClass());
        this.rawType = buildRawType(type);
        this.hashCode = type.hashCode();
    }

    /**
     * Create a TypeCapture using a generic type, this will suffer from type erasure, so only use if for non generic classes.
     *
     * @param klass class to capture
     */
    protected TypeCapture(Class<T> klass) {
        Objects.requireNonNull(klass);
        this.type = klass;
        this.rawType = buildRawType(type);
        this.hashCode = type.hashCode();
    }

    /**
     * Create a TypeCapture using a Type.
     *
     * @param klass java Type
     */
    protected TypeCapture(Type klass) {
        Objects.requireNonNull(klass);
        this.type = klass;
        this.rawType = buildRawType(type);
        this.hashCode = type.hashCode();
    }

    /**
     * When we only have a class, we can get the type from the class.
     * This should not be used with classes that have generic type parameters.
     *
     * @param klass to get type of.
     * @param <T>   type of capture
     * @return the TypeCapture
     */
    public static <T> TypeCapture<T> of(Class<T> klass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * When we only have a class, we can get the type from the class.
     * This should not be used with classes that have generic type parameters.
     *
     * @param klass type to capture.
     * @param <T>   type of capture
     * @return the TypeCapture
     */
    public static <T> TypeCapture<T> of(Type klass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If this class has a generic parameter.
     *
     * @return If this class has a generic parameter
     */
    public boolean hasParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the TypeCapture of the first generic parameter or null if there is none.
     *
     * @return the TypeCapture of the first generic parameter or null if there is none.
     */
    public TypeCapture<?> getFirstParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the TypeCapture of the second generic parameter or null if there is none.
     *
     * @return the TypeCapture of the second generic parameter or null if there is none.
     */
    public TypeCapture<?> getSecondParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get all generic parameter types.
     *
     * @return list of all generic parameter types.
     */
    public List<TypeCapture<?>> getParameterTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the Class representing the component type of an array.
     * If this class does not represent an array class this method returns null.
     *
     * @return component type
     */
    public Class<?> getComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the raw type of this class.
     *
     * @return the raw type of this class.
     */
    public Class<?> getRawType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the name of the class.
     *
     * @return name of the class
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If this class is assignable from a type.
     *
     * @param classType type to check if we are asignable
     * @return If this class is assignable from a type.
     */
    public boolean isAssignableFrom(Type classType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If this type is a array.
     *
     * @return If this type is a array
     */
    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If this type is an Enum.
     *
     * @return If this type is an Enum
     */
    public boolean isEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If this type is an interface.
     *
     * @return If this type is an interface
     */
    public boolean isInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the annotations on this type.
     *
     * @return annotations on this type
     */
    public Annotation[] getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the annotations by type.
     *
     * @param annotationClass annotation class
     * @param <A>             the type of the annotation
     * @return the annotation
     */
    public <A extends Annotation> A[] getAnnotationsByType(Class<A> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the Super class for a type.
     *
     * @param subclass class we are looking for the super class of
     * @return Super class for a type
     */
    protected Type getSuperclassTypeParameter(Class<?> subclass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lifted from Guice TypeLiteral.
     * <a href="https://github.com/google/guice/blob/master/core/src/com/google/inject/TypeLiteral.java">...</a>
     *
     * @param type java type
     * @return class of the raw type
     */
    protected Class<?> buildRawType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
