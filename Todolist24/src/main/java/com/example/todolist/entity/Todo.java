package com.example.todolist.entity;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Where;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "todo")
@Where(clause = "is_deleted = 'N'")
@DynamicUpdate
@EntityListeners(AuditingEntityListener.class)
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(exclude = "taskList")
public class Todo extends AuditInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "title")
	private String title;

	@Column(name = "importance")
	private Integer importance;

	@Column(name = "urgency")
	private Integer urgency;

	@Column(name = "deadline")
	private Date deadline;

	@Column(name = "done")
	private String done;

	@Column(name = "owner_id")
	private Integer ownerId;

	@Column(name = "completed_tasks")
	private Integer completedTasks;

	@Column(name = "version")
	@Version
	private Integer version;

	@Column(name = "is_deleted")
	private String isDeleted;

	//	@CreatedBy
	//	@Column(name = "created_by", updatable = false)
	//	private String createdBy;
	//
	//	@CreatedDate
	//	@Column(name = "created_on", updatable = false)
	//	private LocalDateTime createdOn;
	//
	//	@LastModifiedBy
	//	@Column(name = "lastmodified_by")
	//	private String lastModifiedBy;
	//
	//	@LastModifiedDate
	//	@Column(name = "lastmodified_on")
	//	private LocalDateTime lastModifiedOn;

	@ManyToOne
	@JoinColumns({
			@JoinColumn(name = "category_code", referencedColumnName = "code"),
			@JoinColumn(name = "category_locale", referencedColumnName = "locale"),
	})
	private Category category;

	@OneToMany(mappedBy = "todo", cascade = CascadeType.ALL)
	@OrderBy("id asc")
	private List<Task> taskList = new ArrayList<>();

	@ManyToOne
	@JoinColumn(name = "groups_id")
	private Groups groups;

	// Todoへの参照設定
	public void addTask(Task task) {
		task.setTodo(this);
		taskList.add(task);
	}
}
