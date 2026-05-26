package org.github.gestalt.config.utils;

import org.github.gestalt.config.annotations.ConfigPriority;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Utility class for collections.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class CollectionUtils {

    private CollectionUtils() {
    }

    /**
     * Returns a distinct list based on the value Extractor.
     *
     * @param valueExtractor function to extract the value we are looking for distinct.
     * @param <T>            the type of the collection
     * @return the list of districts
     */
    public static <T> Predicate<T> distinctBy(Function<? super T, Object> valueExtractor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sorts the list based on the annotation ConfigPriority.
     * if the object is missing the annotation it will not be included.
     *
     * @param configPriorityList list of config priorities
     * @param ascending          if we should sort ascending
     * @param <T>                generic type
     * @return list of ordered ConfigPriority based on value, if value is missing it will be omitted
     */
    public static <T> List<T> buildOrderedConfigPriorities(List<T> configPriorityList, boolean ascending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
