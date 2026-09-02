package vn.edu.crs.course_service.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.crs.course_service.dto.CourseDTO;
import vn.edu.crs.course_service.service.CourseService;

@RestController
public class CourseController {
    private final CourseService courseService;

    public CourseController(final CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/public/courses")
    public Page<CourseDTO> getPublicCourses(@RequestParam(required = false) String keyword, Pageable pageable) {
        return this.courseService.search(keyword, pageable);
    }

    @GetMapping("/courses")
    public Page<CourseDTO> search(@RequestParam(required = false) String keyword, Pageable pageable) {
        return this.courseService.search(keyword, pageable);
    }

    // --- BỔ SUNG CÁC HÀM XỬ LÝ THÊM / SỬA / XÓA BÊN DƯỚI ---

    @PostMapping("/courses")
    public ResponseEntity<CourseDTO> createCourse(@RequestBody CourseDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.courseService.create(dto));
    }

    @PutMapping("/courses/{id}")
    public ResponseEntity<CourseDTO> updateCourse(@PathVariable Long id, @RequestBody CourseDTO dto) {
        return ResponseEntity.ok(this.courseService.update(id, dto));
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        this.courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}