/*
 *  Copyright (C) 2026 Evolveum
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 */

package com.evolveum.gizmo;

import static org.testng.Assert.*;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.testng.annotations.Test;

import com.evolveum.gizmo.data.User;
import com.evolveum.gizmo.repository.UserRepository;

/**
 * Smoke test that boots the whole application context (web, security, JPA,
 * repositories) against an in-memory H2 database and checks the essentials:
 * the entity manager is created, the domain model is picked up by the
 * persistence unit and the Spring Data repositories are wired.
 */
@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:gizmo-test;MODE=PostgreSQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password="
})
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
public class SpringApplicationContextTest extends BaseTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void initApplicationContext() {
        assertNotNull(sessionFactoryBean);

        EntityManagerFactory entityManagerFactory = sessionFactoryBean.getObject();
        assertNotNull(entityManagerFactory);

        Set<Class<?>> entityClasses = new HashSet<>();
        entityManagerFactory.getMetamodel().getEntities()
                .forEach(entityType -> entityClasses.add(entityType.getJavaType()));
        assertFalse(entityClasses.isEmpty(), "No entity classes found in the persistence unit");
        assertTrue(entityClasses.contains(User.class), "User entity is missing from the persistence unit");

        assertNotNull(userRepository);
    }
}